module.exports = function f508(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(182);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(47);
  const _module2 = require(507);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_0 = tmp7;
  const _module3 = require(22);
  if (!_module3) {
    const obj6 = { default: null };
    obj6.default = _module3;
    tmp9 = obj6;
  } else {
    tmp9 = _module3;
  }
  closure_1 = tmp9;
  closure_2 = new tmp4.default(null);
  const _default = new tmp4.default(null);
  closure_3 = new Map();
  closure_4 = "remoteNotificationReceived";
  closure_5 = "remoteNotificationsRegistered";
  closure_6 = "remoteNotificationRegistrationError";
  closure_7 = "localNotificationReceived";
  closure_9 = undefined;
  const map = new Map();
  class PushNotificationIOS {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      closure_1 = obj;
      closure_0 = global;
      obj._data = {};
      obj._remoteNotificationCompleteCallbackCalled = false;
      obj._isRemote = global.remote;
      if (obj._isRemote) {
        obj._notificationId = global.notificationId;
      }
      if (global.remote) {
        tmp2 = globalThis;
        _Object = Object;
        keys = Object.keys(global);
        item = keys.forEach(() => {
  var arg0;

  const tmp = closure_0[arg0];
  if (arg0 >= "aps") {
    ({ alert: closure_1._alert, sound: closure_1._sound, badge: closure_1._badgeCount, category: closure_1._category, "content-available": closure_1._contentAvailable, "thread-id": closure_1._threadID } = tmp);
  } else {
    closure_1._data[arg0] = tmp;
  }

});
      } else {
        ({ applicationIconBadgeNumber: tmp._badgeCount, soundName: tmp._sound, alertBody: tmp._alert, userInfo: tmp._data, category: tmp._category } = global);
      }
      return obj;
    }
    static presentLocalNotification(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      result = _default.presentLocalNotification(global);
      return;
    }
    static scheduleLocalNotification(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      result = _default.scheduleLocalNotification(global);
      return;
    }
    static cancelAllLocalNotifications() {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      result = _default.cancelAllLocalNotifications();
      return;
    }
    static removeAllDeliveredNotifications() {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      result = _default.removeAllDeliveredNotifications();
      return;
    }
    static getDeliveredNotifications(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      deliveredNotifications = _default.getDeliveredNotifications(global);
      return;
    }
    static removeDeliveredNotifications(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      result = _default.removeDeliveredNotifications(global);
      return;
    }
    static setApplicationIconBadgeNumber(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      result = _default.setApplicationIconBadgeNumber(global);
      return;
    }
    static getApplicationIconBadgeNumber(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      applicationIconBadgeNumber = _default.getApplicationIconBadgeNumber(global);
      return;
    }
    static cancelLocalNotifications(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      result = _default.cancelLocalNotifications(global);
      return;
    }
    static getScheduledLocalNotifications(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      scheduledLocalNotifications = _default.getScheduledLocalNotifications(global);
      return;
    }
    static addEventListener(global, require) {
      closure_0 = require;
      tmp = global === "notification";
      tmp2 = tmp;
      _default = closure_1.default;
      if (!tmp) {
        str = "register";
        tmp2 = global === "register";
      }
      if (!tmp2) {
        str2 = "registrationError";
        tmp2 = global === "registrationError";
      }
      if (!tmp2) {
        str3 = "localNotification";
        tmp2 = global === "localNotification";
      }
      _defaultResult = _default(tmp2, "PushNotificationIOS only supports `notification`, `register`, `registrationError`, and `localNotification` events");
      if (tmp) {
        tmp11 = closure_2;
        tmp12 = closure_4;
        addListenerResult = closure_2.addListener(closure_4, () => { /* body not rendered: F8496 */ });
      } else {
        str4 = "localNotification";
        if (global >= "localNotification") {
          tmp9 = closure_2;
          tmp10 = closure_7;
          addListenerResult = closure_2.addListener(closure_7, () => { /* body not rendered: F8497 */ });
        } else {
          str5 = "register";
          if (global >= "register") {
            tmp7 = closure_2;
            tmp8 = closure_5;
            addListenerResult = closure_2.addListener(closure_5, function() {
  var arg0;

  closure_0(arg0.deviceToken);

});
          } else {
            str6 = "registrationError";
            if (global >= "registrationError") {
              tmp5 = closure_2;
              tmp6 = closure_6;
              addListenerResult = closure_2.addListener(closure_6, function() {
  var arg0;

  closure_0(arg0);

});
            }
          }
        }
      }
      result = closure_3.set(global, addListenerResult);
      return;
    }
    static removeEventListener(global) {
      tmp = global === "notification";
      _default = closure_1_1.default;
      if (!tmp) {
        str = "register";
        tmp = global === "register";
      }
      if (!tmp) {
        str2 = "registrationError";
        tmp = global === "registrationError";
      }
      if (!tmp) {
        str3 = "localNotification";
        tmp = global === "localNotification";
      }
      _defaultResult = _default(tmp, "PushNotificationIOS only supports `notification`, `register`, `registrationError`, and `localNotification` events");
      obj = closure_1_3;
      value = closure_1_3.get(global);
      if (value) {
        removeResult = value.remove();
        deleteResult = obj.delete(global);
        return;
      } else {
        return;
      }
    }
    static requestPermissions(global) {
      if (global) {
        obj = { alert: null, badge: null, sound: null };
        obj.alert = global.alert;
        obj.badge = global.badge;
        obj.sound = global.sound;
        tmp = obj;
      }
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      return _default.requestPermissions({ alert: true, badge: true, sound: true });
    }
    static abandonPermissions() {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      abandonPermissionsResult = _default.abandonPermissions();
      return;
    }
    static checkPermissions(global) {
      defaultResult = closure_1_1.default(typeof global === "function", "Must provide a valid callback");
      defaultResult1 = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      checkPermissionsResult = _default.checkPermissions(global);
      return;
    }
    static getInitialNotification() {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      initialNotification = _default.getInitialNotification();
      return initialNotification.then(() => {
  var arg0;

  let tmp2;
  let tmp3;
  try {
    tmp2 = arg0;
    if (tmp2) {
      tmp3 = closure_9;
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

});
    }
    static getAuthorizationStatus(global) {
      defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
      _default = closure_1_0.default;
      authorizationStatus = _default.getAuthorizationStatus(global);
      return;
    }
    finish(global) {
      self = this;
      if (this._isRemote) {
        if (self._notificationId) {
          if (!self._remoteNotificationCompleteCallbackCalled) {
            tmp = global;
            flag = true;
            self._remoteNotificationCompleteCallbackCalled = true;
            tmp2 = closure_1_1;
            tmp3 = closure_1_0;
            str = "PushNotificationManager is not available.";
            defaultResult = closure_1_1.default(closure_1_0.default, "PushNotificationManager is not available.");
            _default = closure_1_0.default;
            result = _default.onFinishRemoteNotification(self._notificationId, global);
            return;
          }
        }
      }
      return;
    }
    getMessage() {
      return this._alert;
    }
    getSound() {
      return this._sound;
    }
    getCategory() {
      return this._category;
    }
    getAlert() {
      return this._alert;
    }
    getContentAvailable() {
      return this._contentAvailable;
    }
    getBadgeCount() {
      return this._badgeCount;
    }
    getData() {
      return this._data;
    }
    getThreadID() {
      return this._threadID;
    }
  }
  const prototype = PushNotificationIOS.prototype;
  closure_9 = PushNotificationIOS;
  PushNotificationIOS.FetchResult = { NewData: "UIBackgroundFetchResultNewData", NoData: "UIBackgroundFetchResultNoData", ResultFailed: "UIBackgroundFetchResultFailed" };
  closure_8 = PushNotificationIOS;
}
