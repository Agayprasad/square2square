import { Component, OnInit } from '@angular/core';
import { ApiServiceService } from '../api-service.service';

const KEY = 'time';
const DEFAULT = 120;
declare var Razorpay: any;
@Component({
  selector: 'app-properties',
  templateUrl: './properties.component.html',
  styleUrls: ['./properties.component.css']
})
export class PropertiesComponent implements OnInit {

  constructor(private apiService: ApiServiceService) { }

  allProperties: any[] = []

  ngOnInit(): void {
    this.apiService.getProperties().subscribe(data=>{
      this.allProperties = data;
      console.log(data);
      
    })
  }

  makePayment(property: any){
    var orderId: string;
    let paymentId: string;
    let signature: string;
    let ispaid = false;
    var bookData = {
      email: 'shanmukha@gmail.com',
      // email: 'abc@gmail.com',
      amount: property.price,
    };

    this.apiService.makePayment(bookData).subscribe(
      (res) => {
        console.log('Order created');
        console.log(res);
        if (res.paymentId != '') {
          console.log(true);

          var options = {
            key: 'rzp_test_G6FGLv7baQFcru', // Enter the Key ID generated from the Dashboard
            amount: res.amount*100, // Amount is in currency subunits. Default currency is

            currency: res.currency,
            name: 'Square2Square',
            description: 'Square2Square Property Booking',
            image:
              'https://www.digitaloutlook.com.au/wp-content/uploads/2017/09/future_payment_methods-compressor-1.jpg',
            order_id: res.id, //This is a sample Order ID.
            handler: function (res: {
              razorpay_payment_id: any;
              razorpay_order_id: any;
              razorpay_signature: any;
            }) {
              console.log(res.razorpay_payment_id);
              console.log(res.razorpay_order_id);
              console.log(res.razorpay_signature);
              console.log('Payment Successful');
              orderId = res.razorpay_order_id;
              paymentId = res.razorpay_payment_id;
              signature = res.razorpay_signature;
              ispaid = true;
            },
            prefill: {
              name: 'Carnivryuser1',
              email: bookData.email,
              contact: '111111111',
            },
            notes: {
              address: 'Carnivry Pvt. Ltd.',
            },
            theme: {
              color: '#3399cc',
            },
          };

          // var rzp1 = new Razorpay(options);
          var rzp1 = new Razorpay(options);
          rzp1.on(
            'payment.failed',
            function (response: {
              error: {
                code: any;
                description: any;
                source: any;
                step: any;
                reason: any;
                metadata: { order_id: any; payment_id: any };
              };
            }) {
              console.log(response.error.code);
              console.log(response.error.description);
              console.log(response.error.source);
              console.log(response.error.step);
              console.log(response.error.reason);
              console.log(response.error.metadata.order_id);
              console.log(response.error.metadata.payment_id);

              alert('Sorry! Payment failed.');
            }
          );

          rzp1.open();
          let check = setInterval(() => {
            if (ispaid == true) {
              this.apiService.updatePayment(res.paymentId, 'SUCCESS').subscribe(()=>{});
              
              clearInterval(check);
              let bookedProperty = {
                "address": {
                  "city": property.address.city,
                  "locality": property.address.locality,
                  "pincode": property.address.pincode,
                  "propertyNumber": property.address.propertyNumber,
                  "state": property.address.state
                },
                "amountPaid": property.amount,
                "area": property.area,
                "areaDetails": property.areaDetails,
                "areaType": "Built_up",
                "buildingName": property.buildingName,
                "customerEmailId": "agayprasadsharma29@gmail.com",
                "level": property.level,
                "ownerEmailId": property.emailId,
                "price": property.price,
                "propertyId": property.propertyId,
                "propertyImages": property.propertyImages,      
                "propertyValue": property.propertyValue,
                "propertytype": property.propertyType,
                "status": "Booked"
              }
              this.apiService.bookProperty(bookedProperty).subscribe(data=>{
                console.log(data);
                
              })
            }
          }, 10000);
        }
      },
      (error) => {
        console.log(error);
      }
    );
  }

}
