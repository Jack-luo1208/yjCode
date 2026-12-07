function f8500(arg0) {
  let tmp2;
  let tmp3;
  try {
    tmp2 = arg0;
    if (tmp2) {
      tmp3 = closure_1_9;
    }
    return tmp2;
  } catch (e) {
    const self = this;
    if (typeof tmp3 !== "function") {
      const merged = Object.assign();
    }
    const obj = Object.create(tmp3.prototype);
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
      tmp2 = obj;
    } else {
      ({ applicationIconBadgeNumber: tmp4._badgeCount, soundName: tmp4._sound, alertBody: tmp4._alert, userInfo: tmp4._data, category: tmp4._category } = arg0);
      tmp2 = obj;
    }
  }
}
