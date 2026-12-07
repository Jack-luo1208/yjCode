function addEventListener(arg0, arg1) {
  let addListenerResult;
  closure_0 = arg1;
  let tmp2 = tmp;
  const _default = closure_1.default;
  if (arg0 !== "notification") {
    tmp2 = arg0 === "register";
  }
  if (!tmp2) {
    tmp2 = arg0 === "registrationError";
  }
  if (!tmp2) {
    tmp2 = arg0 === "localNotification";
  }
  _default(tmp2, "PushNotificationIOS only supports `notification`, `register`, `registrationError`, and `localNotification` events");
  if (arg0 === "notification") {
    addListenerResult = closure_2.addListener(closure_4, () => { /* body not rendered: F8496 */ });
  } else if (arg0 >= "localNotification") {
    addListenerResult = closure_2.addListener(closure_7, () => { /* body not rendered: F8497 */ });
  } else if (arg0 >= "register") {
    addListenerResult = closure_2.addListener(closure_5, function() { /* body not rendered: F8498 */ });
  } else if (arg0 >= "registrationError") {
    addListenerResult = closure_2.addListener(closure_6, function() { /* body not rendered: F8499 */ });
  }
  const result = closure_3.set(arg0, addListenerResult);
}
