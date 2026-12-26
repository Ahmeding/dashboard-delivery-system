import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, NgForm, Validators} from "@angular/forms";
import {ActivatedRoute, Router} from "@angular/router";
import {AlertService} from "../../../../../services/alert/alert.service";
import {DateUtilsService} from "../../../../../services/date-utils/date-utils.service";
import {EmploymentContractResponse} from "../../../../../../ds-api/src/models/employment-contract-response";
import {EmploymentContractRequest} from "../../../../../../ds-api/src/models/employment-contract-request";
import {DriverResponse} from "../../../../../../ds-api/src/models/driver-response";
import {EmploymentContractService} from "../../../../../../ds-api/src/services/employment-contract.service";
import {DriverService} from "../../../../../../ds-api/src/services/driver.service";

@Component({
  selector: 'app-new-contract',
  templateUrl: './new-contract.component.html',
  styleUrls: ['./new-contract.component.scss']
})
export class NewContractComponent  implements OnInit{

  selectedContract!: EmploymentContractResponse;
  contract!: EmploymentContractRequest;
  allDrivers: DriverResponse[]=[];
  /**---------------------**/
  contractForm: FormGroup= new FormGroup({});
  contractValue: EmploymentContractResponse={};
  cId:number |null=null;
  /**---------------------**/

  constructor(
    private router:Router,
    private route:ActivatedRoute,
    private contractService:EmploymentContractService,
    private driverService:DriverService,
    private alertService:AlertService,
    private dateUtils:DateUtilsService) {
  }

  ngOnInit(): void {
    this.getAllDrivers();
    this.initForm();


    this.cId=Number(this.route.snapshot.paramMap.get('id'));
    if(this.cId){
      this.loadRepairToEdit(this.cId);
    }
  }

  private getAllDrivers() {
    this.driverService.findAllDriver().subscribe({
      next:(allDriversResponse)=>{
        this.allDrivers=allDriversResponse  ;
        this.contractForm.patchValue({
          driver: this.contractValue?.driverId || null
        });
      },
      error:(err)=>{
      }
    })
  }
  initForm(){
    this.contractForm= new FormGroup({
      id: new FormControl(this.contractValue?.id || null), // Ensure id is included
      driverId: new FormControl(this.contractValue?.driverId || null,Validators.required),
      contractType: new FormControl(this.contractValue?.contractType || '',Validators.required),
      startDate: new FormControl(this.contractValue?.startDate || '',Validators.required),
      endDate: new FormControl(this.contractValue?.endDate ?? null),
    });

    this.updateEndDateValidation(this.contractForm.get('contractType')?.value);
    this.contractForm.get('contractType')?.valueChanges
      .subscribe(type=>{
        this.updateEndDateValidation(type);
      });
  }
  private updateEndDateValidation(type: string | null): void {
    const endDate = this.contractForm.get('endDate');

    if (type === 'CDD') {
      endDate?.setValidators([Validators.required]);
    } else {
      endDate?.clearValidators();
      endDate?.setValue(null);
    }

    endDate?.updateValueAndValidity();
  }

  loadRepairToEdit(rId:number){
    this.contractService.findEmploymentContractById({id:rId}).subscribe({
      next:(contractToEditResponse)=>{
        this.contractValue= contractToEditResponse;
        // Find and set the matching vehicle object reference
        const matchingDriver = this.allDrivers.find(d => d.id === this.contractValue.driverId);
        this.contractForm.patchValue({
          driver: matchingDriver, // Set the vehicle reference
          contractType: this.contractValue.contractType,
          startDate: this.dateUtils.setToInputDate(this.contractValue.startDate),
          endDate: this.dateUtils.setToInputDate(this.contractValue.endDate),
        });
      },
      error:(err)=>{
      }
    })
  }

  onSubmit() {
    if(this.contractForm.valid){
      const contractData: EmploymentContractRequest=this.contractForm.value;
      if(this.contractValue?.id){
        contractData.id =this.contractValue.id;
        this.saveContract(contractData,"Updating","updating");
      }else{
        this.saveContract(contractData,"Registration","registering");
      }
    }
  }

  saveContract(contractData: EmploymentContractRequest, successMsg: string, errorMsg: string){
    this.contractService.saveEmploymentContract({body:contractData}).subscribe({
      next:(response)=>{
        this.alertService.alertSuccess(successMsg+" completed successfully!")
        this.navigateToContractList();
      },
      error:(err)=>{
        this.alertService.alertError("An error occurred while "+errorMsg+" the contract.")

      }
    });
  }
  navigateToContractList() {
    this.router.navigate(['drivers','contracts'])
  }
}
