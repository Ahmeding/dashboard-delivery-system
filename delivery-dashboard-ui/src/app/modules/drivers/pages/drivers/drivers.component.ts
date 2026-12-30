import {Component, OnInit} from '@angular/core';
import {ConfirmBoxEvokeService} from "@costlydeveloper/ngx-awesome-popup";
import {AlertService} from "../../../../services/alert/alert.service";
import {NgForm} from "@angular/forms";
import {Router} from "@angular/router";
import {
  ViewVehiculeModalComponent
} from "../../../vehicles/pages/vehicles/view-vehicule-modal/view-vehicule-modal.component";
import {ViewDriverModalComponent} from "./view-driver-modal/view-driver-modal.component";
import {NgbModal} from "@ng-bootstrap/ng-bootstrap";
import {StringUtilsService} from "../../../../services/string-utils/string-utils.service";
import {AddressRequest} from "../../../../../ds-api/src/models/address-request";
import {AddressResponse} from "../../../../../ds-api/src/models/address-response";
import {DriverRequest} from "../../../../../ds-api/src/models/driver-request";
import {PageResponseDriverResponse} from "../../../../../ds-api/src/models/page-response-driver-response";
import {DriverResponse} from "../../../../../ds-api/src/models/driver-response";
import {DriverService} from "../../../../../ds-api/src/services/driver.service";
import { finalize } from 'rxjs/operators';
@Component({
  selector: 'app-drivers',
  templateUrl: './drivers.component.html',
  styleUrls: ['./drivers.component.scss']
})
export class DriversComponent implements OnInit{
  /** Tracks drivers whose operational status is being updated. */
  readonly pendingStatusChanges = new Set<number>();
  addressReq!:AddressRequest;
  selectedAddress:AddressResponse | undefined={};
  isAddNewFormSubmitted:boolean=false;
  driver!:DriverRequest;
  allDriversResponse: PageResponseDriverResponse={};
  selectedDriver: DriverResponse={};
  page: number = 0;
  size: number = 5;



  constructor(
    private modalService: NgbModal,
    private confirmBoxService:ConfirmBoxEvokeService,
    private alertService:AlertService,
    private stringUtilsService:StringUtilsService,
    private driverService:DriverService,
    private router:Router
  ) {
  }

  ngOnInit(): void {
    this.getAllDrivers();
  }

  getAllDrivers(){
    this.driverService.findAllDriversPageable({
      page: this.page,
      size: this.size
    }).subscribe({
        next:(drivers)=>{
          this.allDriversResponse= drivers;
        },
        error:(err)=>{
          console.log(err);
        }
      }

    )
  }


  /**
   * Updates the driver's operational status after confirmation.
   * Login access remains unchanged.
   *
   * @param driver The driver whose operational status must be updated.
   */
  changeOperationalStatus(driver: DriverResponse): void {

    const { id, operationalActive } = driver;

    if (
      id == null ||
      operationalActive == null ||
      this.pendingStatusChanges.has(id)
    ) {
      return;
    }

    const active = !operationalActive;

    const action = active
      ? 'Allow assignments'
      : 'Block assignments';

    this.confirmBoxService.customFour(
      `${action} for ${driver.firstname} ${driver.lastname}?`,
      'Login access and existing assignments will remain unchanged.',
      'Confirm',
      'Cancel'
    ).subscribe(resp => {

      if (!resp.success || this.pendingStatusChanges.has(id)) {
        return;
      }

      this.pendingStatusChanges.add(id);

      this.driverService.updateDriverIsActive({
        id,
        isactive: active
      })
        .pipe(
          finalize(() => this.pendingStatusChanges.delete(id))
        )
        .subscribe({
          next: updated => {

            driver.operationalActive = updated.operationalActive;

            this.alertService.alertSuccess(
              active
                ? 'Assignments allowed.'
                : 'Assignments blocked.'
            );
          },

          error: () => {
            this.alertService.alertWarning(
              'Could not update assignment eligibility.'
            );
          }
        });
    });
  }


  addNewDriver(form: NgForm) {
    form.form.markAllAsTouched();
    this.isAddNewFormSubmitted = true;
    if(form.valid){
      if(this.driver.id!==null){
        this.driver.address=this.addressReq;
       // this.driver.enable=false;
        console.log(this.driver.birthDate);
        this.driverService.saveDriver({
          body:this.driver
        }) .subscribe({
          next:()=>{
            this.getAllDrivers();
            this.alertService.alertSuccess("Driver saved successfully!")
            this.resetForm(form);
          },
          error:(err)=>{
            console.log(err);
            this.alertService.alertError("Failed to save the driver.")
          }
        })
      }else{
        this.driverService.saveDriver({
          body:this.driver
        }) .subscribe({
          next:()=>{
            this.getAllDrivers();
            this.alertService.alertSuccess("Driver editing successfully!")
          },
          error:(err)=>{
            console.log(err);
            this.alertService.alertError("Failed to edit the driver.")
          }
        })
      }
    }else {
      this.alertService.alertError('You must fill in the required fields.');
    }
  }

  updateDriver(driver: DriverRequest, editForm: NgForm) {
    this.isAddNewFormSubmitted = true;
    editForm.form.markAllAsTouched();

    if(editForm.valid){
      this.driverService.saveDriver({
        body:driver
      }).subscribe({
        next:(res)=>{
          console.log(res);
          this.getAllDrivers();
          this.resetForm(editForm);
          this.alertService.alertSuccess("Driver editing successfully!");
          setTimeout(()=>{
            window.location.reload();
          },10)
        },error:(err)=>{
          this.alertService.alertError("An error occurred while saving a driver");
          console.log(err);
        }
      })
    }else{
      this.alertService.alertError('You must fill in the required fields.');
    }

  }

  driverEdit(id: number | undefined) {
    this.driverService.findDriverById({
      id:id as number
    }).subscribe({
      next:(res)=>{
        this.selectedDriver=res;
        /*const dateString =  JSON.stringify(this.selectedDriver.dateOfBirth);
        this.selectedDriver.dateOfBirth=this.convertDate(JSON.parse(dateString))*/
        this.selectedAddress=this.selectedDriver.address
      },
      error:(err)=>{
        this.alertService.alertError("error no driver with this id : " + id)
        console.log(err);
      }
    });
  }

  convertDate(dateArray: number[] ) :string{
    const year= dateArray[0];
    const month= dateArray[1].toString().padStart(2,'0');
    const day= dateArray[2].toString().padStart(2,'0');
    return `${year}-${month}-${day}`;
  }

  private resetForm(form: NgForm) {
    form.resetForm();  // Reset the form state and clear input values
    this.driver!;   // Reset the driver object to its initial state
    this.isAddNewFormSubmitted = false; // Reset the submitted state
  }

  goToFirstPage() {
    this.page=0;
    this.getAllDrivers();
  }

  goToPreviousPage() {
    this.page--;
    this.getAllDrivers();
  }

  goToNextPage() {
    this.page++;
    this.getAllDrivers();
  }

  goToLastPage() {
    this.page=this.allDriversResponse.totalPages as number -1;
    this.getAllDrivers();
  }

  goToPage(index: number) {
    this.page = index;
    this.getAllDrivers();
  }

  get isLastPage():boolean{
    return this.page == this.allDriversResponse.totalPages as number -1;
  }

  goToNewDriver() {
    this.router.navigate(['drivers','new-driver']);
  }

  openDriverModal(driver: DriverResponse) {
    const modalRef = this.modalService.open(ViewDriverModalComponent, { size: 'xl' });
    modalRef.componentInstance.selectedDriver = driver;  // Pass data to modal
  }

  goToUpdateDriver(id: number) {
    this.router.navigate(['drivers','edit-driver',id])
  }

  handleDeleteDriver(driver_id: number | undefined) {
    if (driver_id === undefined) {
      this.alertService.alertError('Driver ID is missing. Unable to delete driver.');
      return;
    }
    this.confirmBoxService.customFour(`Are you sure you want to delete this driver ?`, 'This action is irreversible!', 'Confirme', 'Cancel').subscribe(
      resp => {
        this.deleteDriver(driver_id);
      },
      (err) => {
        this.alertService.alertError(err.error !== null ? err.error.message : `Unable to delete driver`);
      }
    )
  }

  private deleteDriver(driver_id: number) {
    this.driverService.deleteDriver({
      id:driver_id
    }).subscribe({
      next:(res)=>{
        console.log(res);
        this.getAllDrivers();
        this.alertService.alertInfo("Driver deleted successfully.")
      },error:(err)=>{
        console.log(err);
        this.alertService.alertWarning("An error occurred while deleting the driver. Please try again.")
      }
    })
  }

  capitalizeName(name: string | undefined) {
    return this.stringUtilsService.capitalizeName(name!);
  }
}
