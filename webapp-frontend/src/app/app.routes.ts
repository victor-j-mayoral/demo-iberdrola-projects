import { Routes } from '@angular/router';

import { HomeComponent } from './pages/index/home.component';

import { AppJava } from './pages/java/java.component';
import { AppPython } from './pages/python/python.component';

import { NotFoundComponent } from './pages/not-found/not-found.component';


export const routes: Routes = [

      // Opens index when visiting the application root
    { path: '', redirectTo: 'index', pathMatch: 'full' },

    { path: 'index', component: HomeComponent },

    { path: 'java', component: AppJava },
    { path: 'python', component: AppPython },

    // If URL does not fit with any path, then this page is shown
    { path: '**', component: NotFoundComponent }
];