function f8496(arg0) {
  const tmp = closure_1_0;
  const tmp2 = closure_2_9;
  if (typeof closure_2_9 !== "function") {
    const merged = Object.assign();
  }
  const obj = Object.create(tmp2.prototype);
  closure_129_1 = obj;
  closure_129_0 = arg0;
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
    ({ applicationIconBadgeNumber: tmp3._badgeCount, soundName: tmp3._sound, alertBody: tmp3._alert, userInfo: tmp3._data, category: tmp3._category } = arg0);
  }
  tmp(obj);
}
