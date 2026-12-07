function checkPermissions(arg0) {
  closure_1_1.default(typeof arg0 === "function", "Must provide a valid callback");
  closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
  const _default = closure_1_0.default;
  _default.checkPermissions(arg0);
}
