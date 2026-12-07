function removeEventListener(arg0) {
  let tmp = arg0 === "notification";
  const _default = closure_1_1.default;
  if (!tmp) {
    tmp = arg0 === "register";
  }
  if (!tmp) {
    tmp = arg0 === "registrationError";
  }
  if (!tmp) {
    tmp = arg0 === "localNotification";
  }
  _default(tmp, "PushNotificationIOS only supports `notification`, `register`, `registrationError`, and `localNotification` events");
  const value = closure_1_3.get(arg0);
  const obj = closure_1_3;
  if (value) {
    value.remove();
    obj.delete(arg0);
  }
}
