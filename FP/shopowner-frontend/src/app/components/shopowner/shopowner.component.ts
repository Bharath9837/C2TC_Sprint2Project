import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ShopownerService } from '../../services/shopowner.service';

@Component({
  selector: 'app-shopowner',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './shopowner.component.html',
  styleUrls: ['./shopowner.component.css']
})
export class ShopownerComponent implements OnInit {

  shopowners: any[] = [];

  newOwner = {
    name: '',
    shopName: '',
    shopNumber: '',
    phone: ''   
  };

  isEditMode = false;
  editingId: number | null = null;

  constructor(private service: ShopownerService) {}

  ngOnInit(): void {
    this.loadOwners();
  }

  loadOwners() {
    this.service.getAll().subscribe({
      next: (data) => {
        this.shopowners = data;
      },
      error: (err) => console.error("Load error:", err)
    });
  }

  saveOwner() {

    if (this.isEditMode && this.editingId !== null) {

      this.service.update(this.editingId, this.newOwner).subscribe({
        next: () => {
          this.loadOwners();
          this.resetForm();
        },
        error: (err) => console.error("Update error:", err)
      });

    } else {

      this.service.add(this.newOwner).subscribe({
        next: () => {
          this.loadOwners();
          this.resetForm();
        },
        error: (err) => console.error("Add error:", err)
      });

    }
  }

  editOwner(owner: any) {
    this.isEditMode = true;
    this.editingId = owner.id;

    this.newOwner = {
      name: owner.name,
      shopName: owner.shopName,
      shopNumber: owner.shopNumber,
      phone: owner.phone   
    };
  }

  deleteOwner(id: number) {
    if (!confirm("Are you sure you want to delete?")) return;

    this.service.delete(id).subscribe({
      next: () => this.loadOwners(),
      error: (err) => console.error("Delete error:", err)
    });
  }

  resetForm() {
    this.newOwner = {
      name: '',
      shopName: '',
      shopNumber: '',
      phone: ''   
    };

    this.isEditMode = false;
    this.editingId = null;
  }
}
