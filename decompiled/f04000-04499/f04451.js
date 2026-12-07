function requestPermissions(arg0) {
  if (arg0) {
    const obj = { alert: null, badge: null, sound: null };
    obj.alert = arg0.alert;
    obj.badge = arg0.badge;
    obj.sound = arg0.sound;
  }
  closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
  const _default = closure_1_0.default;
  return _default.requestPermissions({ alert: true, badge: true, sound: true });
}
