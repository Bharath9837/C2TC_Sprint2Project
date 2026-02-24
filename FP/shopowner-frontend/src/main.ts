import { bootstrapApplication } from '@angular/platform-browser';
import { provideHttpClient } from '@angular/common/http';
import { ShopownerComponent } from './app/components/shopowner/shopowner.component';

bootstrapApplication(ShopownerComponent, {
  providers: [provideHttpClient()]
}).catch(err => console.error(err));
