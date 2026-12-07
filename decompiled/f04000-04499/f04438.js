function PushNotificationIOS(arg0) {
  const obj = Object.create(new.target.prototype);
  closure_1 = obj;
  closure_0 = arg0;
  obj._data = {};
  obj._remoteNotificationCompleteCallbackCalled = false;
  obj._isRemote = arg0.remote;
  if (obj._isRemote) {
    obj._notificationId = arg0.notificationId;
  }
  if (arg0.remote) {
    const _Object = Object;
    const keys = Object.keys(arg0);
    const item = keys.forEach(() => { /* body not rendered: F8495 */ });
  } else {
    ({ applicationIconBadgeNumber: tmp._badgeCount, soundName: tmp._sound, alertBody: tmp._alert, userInfo: tmp._data, category: tmp._category } = arg0);
  }
  return obj;
}
