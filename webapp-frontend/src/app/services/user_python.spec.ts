import { TestBed } from '@angular/core/testing';
import { UserPythonService } from './user_python';


describe('User', () => {
  let service: UserPythonService;

  beforeEach(() => {
    TestBed.configureTestingModule({
            providers: [UserPythonService],  
    });
    service = TestBed.inject(UserPythonService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});