<html xmlns="http://www.w3.org/1999/xhtml">
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
  <title>Square2Square</title>
</head>

<body>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr>
    <td align="center" valign="top" bgcolor="#838383"
        style="background-color: #838383;"><br> <br>
      <table width="600" border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td align="center" valign="top" bgcolor="#d3be6c"
              style="background-color: #d3be6c; font-family: Arial, Helvetica, sans-serif; font-size: 13px; color: #000000; padding: 0px 15px 10px 15px;">

            <div style="font-size: 48px; color:blue;">
              <b>Square2Square</b>
            </div>

            <div style="font-size: 24px; color: #555100;">
              <br> Sending Email using Spring Boot with <b>FreeMarker
              template !!! <br>
            </div>
            <div>
              <br> Square2square is a real estate platform where we sell plots,flats,villas,etc.<br> at one platform<br>
              you can find your dream property
              <br> This website helps you find the properties easily<br>
              <br>Here our first priority is customer <br> <br>
              <br> <br>
              <b>${email.ownerEmailId}</b>
              <b>${email.customerEmailId}</b>
              <b>${email.propertyId}</b>
              <b>${email.buildingName}</b>
              <b>${email.price}</b>
              <b>${email.address.propertyNumber}</b>
              <b>${email.address.city}</b>
              <b>${email.address.locality}</b>
              <b>${email.address.state}</b>
              <b>${email.address.pincode}</b>
              <b>${email.propertytype}</b>
              <b>${email.level}</b>
              <b>${email.areaDetails}</b>
              <b>${email.area}</b>
              <b>${email.areaType}</b>
              <b>${email.status}</b>
              <b>${email.paymentTransactionId}</b>
              <b>${email.amountPaid}</b>

              <br>
            </div>
          </td>
        </tr>
      </table> <br> <br></td>
  </tr>
</table>
</body>
</html>