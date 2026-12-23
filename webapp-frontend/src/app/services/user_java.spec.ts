import { TestBed } from '@angular/core/testing';
import { UserJavaService } from './user_java';


describe('User', () => {
  let service: UserJavaService;

  beforeEach(() => {
    TestBed.configureTestingModule({
            providers: [UserJavaService],  
    });
    service = TestBed.inject(UserJavaService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});