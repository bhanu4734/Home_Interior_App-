import { Routes } from '@angular/router';

import { HomePageComponent } from './pages/home/home.component';
import { DesignsPageComponent } from './pages/designs/designs.component';
import { SessionsPageComponent } from './pages/sessions/sessions.component';
import { LoginPageComponent } from './pages/login/login.component';

export const routes: Routes = [
	{ path: '', component: HomePageComponent },
	{ path: 'designs', component: DesignsPageComponent },
	{ path: 'sessions', component: SessionsPageComponent },
	{ path: 'login', component: LoginPageComponent },
	{ path: '**', redirectTo: '' }
];
