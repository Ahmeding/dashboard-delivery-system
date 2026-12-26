import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, Validators} from "@angular/forms";
import {ActivatedRoute, Router} from "@angular/router";
import {AlertService} from "../../../../../services/alert/alert.service";
import {DateUtilsService} from "../../../../../services/date-utils/date-utils.service";
import {DriverRequest} from "../../../../../../ds-api/src/models/driver-request";
import {DriverService} from "../../../../../../ds-api/src/services/driver.service";
import { Observable, finalize } from 'rxjs';
import { DriverUpdateRequest }
  from '../../../../../../ds-api/src/models/driver-update-request';
import { DriverResponse }
  from '../../../../../../ds-api/src/models/driver-response';
import {RoleRequest} from "../../../../../../ds-api/src/models/role-request";

interface RandomCity {
  city: string;
  postalCode: string;
}
@Component({
  selector: 'app-new-driver',
  templateUrl: './new-driver.component.html',
  styleUrls: ['./new-driver.component.scss']
})
export class NewDriverComponent  implements OnInit {


  currentDriver?: DriverResponse;
  driverId: number | null = null;
  driverForm!: FormGroup;
  isLoading = false;
  isEditMode=false;
  pageTitle='Create new Driver';
  submitButtonLabel='Save Driver';


  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private driverService: DriverService,
    private dateUtils: DateUtilsService,
    private alertService: AlertService) {
  }

  // 1. Sans identifiant, on affiche un formulaire de création.
  // Avec un identifiant, on charge le chauffeur à modifier.
  ngOnInit(): void {
    this.initForm();
    const id= this.route.snapshot.paramMap.get('id');

    if (id !== null) {
      this.driverId= Number(id);
      this.isEditMode=true;
      this.pageTitle = 'Edit Driver';
      this.submitButtonLabel='Update Driver';
      if(!Number.isSafeInteger(this.driverId)|| this.driverId<=0){
        this.driverForm.disable();
        this.alertService.alertError('Invalid ID.');
        return;
      }

      this.loadDriverToEditing(this.driverId);
    }
  }

  // 2. Le même formulaire sert à la création et à la modification.
  private initForm():void {
      this.driverForm = new FormGroup({
        firstname: new FormControl( '', [Validators.required]),
        lastname: new FormControl('', [Validators.required]),
        email: new FormControl('', [Validators.required, Validators.email]),

        password: new FormControl('', [
          Validators.required,
          Validators.pattern(/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/)
        ]),

        phoneNbr: new FormControl('', [
          Validators.required, Validators.pattern(/^\+?[0-9]{8,17}$/)
        ]),
        birthDate: new FormControl('', Validators.required),
        drivingLicenseNbr: new FormControl('', Validators.required),
        drivingLicenseType: new FormControl('', Validators.required),
        experienceLevel: new FormControl('', Validators.required),
        rib: new FormControl('', Validators.required),
        secuNbr: new FormControl('', [
          Validators.required, Validators.pattern(/^(\d{13}|\d{15})$/)
        ]),


        address: new FormGroup({
          street: new FormControl('', Validators.required),
          additionalInfo: new FormControl(''),
          postalCode: new FormControl('', [
            Validators.required, Validators.pattern(/^\d{5}$/)
          ]),
          country: new FormControl('', Validators.required),
          city: new FormControl('', Validators.required)
        })
      })
    }

// 3. GET : récupérer la fiche puis remplir les champs correspondants.
  private loadDriverToEditing(id: number) : void {
    this.isLoading = true;
    this.driverForm.disable();
    this.driverService.findDriverById({id: id}).subscribe({
      next: (driver: DriverResponse) => {
        this.isLoading = false;
        if (!driver || driver.id !== id) {
          this.alertService.alertError('invalid driver file')
          return;
        }
        this.currentDriver = driver;
        this.driverForm.patchValue(driver);
        this.driverForm.enable();

        // On ne change pas le mot de passe depuis la fiche.
        this.driverForm.get('password')?.disable();
        // La réponse actuelle du serveur ne contient pas la date de naissance.
        this.driverForm.get('birthDate')?.disable();
        // Certains anciens chauffeurs n'ont pas encore de niveau.
        const level = this.driverForm.get('experienceLevel');
        level?.clearValidators();
        level?.updateValueAndValidity();
      }, error: () => {
        this.isLoading = false;
        this.alertService.alertError('Unable to load driver file');
      }
    });

  }

    // 4. Le bouton Enregistrer appelle cette méthode dans les deux cas.

    onSubmit():void {
    if (this.isLoading || this.driverForm.disabled) {
      return;
    }
    if(this.driverForm.invalid) {
    this.driverForm.markAllAsTouched();
    return;
    }

    if(this.driverId ===null) {
    this.saveDriver();
    }else {
      this.updateDriver(this.driverId);

    }

  }
  // 5. POST : créer un nouveau chauffeur.
  private saveDriver():void{
    const form=this.driverForm.value;

    const driver : DriverRequest={
      firstname:form.firstname,
      lastname: form.lastname,
      email: form.email,
      password: form.password,
      phoneNbr: form.phoneNbr,
      birthDate: form.birthDate,
      drivingLicenseNbr: String(form.drivingLicenseNbr),
      drivingLicenseType: form.drivingLicenseType,
      experienceLevel: form.experienceLevel,
      rib: form.rib,
      secuNbr: String(form.secuNbr),
      address: form.address,
      roles: [{ name: 'ROLE_DRIVER' }],
      // Le contrat est saisi séparément une fois le chauffeur créé.
      employmentContracts: []
    }
    this.isLoading=true;
    this.driverService.saveDriver({body:driver}).subscribe({
      next: ()=>{
        this.isLoading =false;
        this.alertService.alertSuccess('New Driver succssfully added');
        this.navigateToDriverList();
      },error:()=>{
        this.isLoading=false;
        this.alertService.alertError('Unabel to create new Driver')
      }
    })
  }


  // 6. PATCH : modifier le chauffeur dont l'identifiant est dans l'URL.
  private updateDriver(id:number):void{
    if(!this.currentDriver||this.currentDriver.id!==id){
      this.alertService.alertError('Recharge la fiche du chauffeur.');
      return;
    }
    if (!this.driverForm.dirty) {
      this.alertService.alertInfo('Aucune modification à enregistrer.');
      return;
    }
    // Le DTO actuel impose les rôles. On conserve ceux reçus par le GET.
    if (!this.currentDriver.roles?.length) {
      this.alertService.alertError('Rôles du chauffeur indisponibles.');
      return;
    }


    const roles: RoleRequest[] = [];

    for (const role of this.currentDriver.roles) {
      if (!role.name) {
        this.alertService.alertError('Rôle du chauffeur incomplet.');
        return;
      }
      roles.push({ name: role.name });
    }


    const form = this.driverForm.value;

    // Le client généré impose ces deux champs dans le PATCH.
    // Le l minuscule de drivinglicenseNbr correspond au DTO de modification.
    const driver: DriverUpdateRequest = {
      drivinglicenseNbr: String(form.drivingLicenseNbr),
      roles: roles
    };

    // dirty signifie que l'utilisateur a modifié le champ.
    if (this.driverForm.get('firstname')?.dirty) {
      driver.firstname = form.firstname;
    }
    if (this.driverForm.get('lastname')?.dirty) {
      driver.lastname = form.lastname;
    }
    if (this.driverForm.get('email')?.dirty) {
      driver.email = form.email;
    }
    if (this.driverForm.get('phoneNbr')?.dirty) {
      driver.phoneNbr = form.phoneNbr;
    }
    if (this.driverForm.get('drivingLicenseType')?.dirty) {
      driver.drivinglicenseType = form.drivingLicenseType;
    }
    if (this.driverForm.get('experienceLevel')?.dirty && form.experienceLevel) {
      driver.experienceLevel = form.experienceLevel;
    }
    if (this.driverForm.get('rib')?.dirty) {
      driver.rib = form.rib;
    }
    if (this.driverForm.get('secuNbr')?.dirty) {
      driver.secuNbr = String(form.secuNbr);
    }
    if (this.driverForm.get('address')?.dirty) {
      driver.address = form.address;
    }

    this.isLoading = true;

    this.driverService.updateDriverInfo({
      driverId: id,
      body: driver
    }).subscribe({
      next: () => {
        this.isLoading = false;
        this.alertService.alertSuccess('Chauffeur modifié avec succès.');
        this.navigateToDriverList();
      },
      error: () => {
        this.isLoading = false;
        this.alertService.alertError('Impossible de modifier le chauffeur.');
      }
    });
  }
  navigateToDriverList() {
    this.router.navigate(['drivers', 'all'])
    console.log("tolist");
  }



}
