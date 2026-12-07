module.exports = function f505(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() { /* body not rendered: F4427 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(207);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(504);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(22);
  if (!_module2) {
    const obj6 = { default: null };
    obj6.default = _module2;
    tmp8 = obj6;
  } else {
    tmp8 = _module2;
  }
  closure_2 = tmp8;
  require(47).default;
  const frozen = Object.freeze({ GRANTED: "granted", DENIED: "denied", NEVER_ASK_AGAIN: "never_ask_again" });
  closure_3 = frozen;
  const frozen1 = Object.freeze({ READ_CALENDAR: "android.permission.READ_CALENDAR", WRITE_CALENDAR: "android.permission.WRITE_CALENDAR", CAMERA: "android.permission.CAMERA", READ_CONTACTS: "android.permission.READ_CONTACTS", WRITE_CONTACTS: "android.permission.WRITE_CONTACTS", GET_ACCOUNTS: "android.permission.GET_ACCOUNTS", ACCESS_FINE_LOCATION: "android.permission.ACCESS_FINE_LOCATION", ACCESS_COARSE_LOCATION: "android.permission.ACCESS_COARSE_LOCATION", ACCESS_BACKGROUND_LOCATION: "android.permission.ACCESS_BACKGROUND_LOCATION", RECORD_AUDIO: "android.permission.RECORD_AUDIO", READ_PHONE_STATE: "android.permission.READ_PHONE_STATE", CALL_PHONE: "android.permission.CALL_PHONE", READ_CALL_LOG: "android.permission.READ_CALL_LOG", WRITE_CALL_LOG: "android.permission.WRITE_CALL_LOG", ADD_VOICEMAIL: "com.android.voicemail.permission.ADD_VOICEMAIL", READ_VOICEMAIL: "com.android.voicemail.permission.READ_VOICEMAIL", WRITE_VOICEMAIL: "com.android.voicemail.permission.WRITE_VOICEMAIL", USE_SIP: "android.permission.USE_SIP", PROCESS_OUTGOING_CALLS: "android.permission.PROCESS_OUTGOING_CALLS", BODY_SENSORS: "android.permission.BODY_SENSORS", BODY_SENSORS_BACKGROUND: "android.permission.BODY_SENSORS_BACKGROUND", SEND_SMS: "android.permission.SEND_SMS", RECEIVE_SMS: "android.permission.RECEIVE_SMS", READ_SMS: "android.permission.READ_SMS", RECEIVE_WAP_PUSH: "android.permission.RECEIVE_WAP_PUSH", RECEIVE_MMS: "android.permission.RECEIVE_MMS", READ_EXTERNAL_STORAGE: "android.permission.READ_EXTERNAL_STORAGE", READ_MEDIA_IMAGES: "android.permission.READ_MEDIA_IMAGES", READ_MEDIA_VIDEO: "android.permission.READ_MEDIA_VIDEO", READ_MEDIA_AUDIO: "android.permission.READ_MEDIA_AUDIO", READ_MEDIA_VISUAL_USER_SELECTED: "android.permission.READ_MEDIA_VISUAL_USER_SELECTED", WRITE_EXTERNAL_STORAGE: "android.permission.WRITE_EXTERNAL_STORAGE", BLUETOOTH_CONNECT: "android.permission.BLUETOOTH_CONNECT", BLUETOOTH_SCAN: "android.permission.BLUETOOTH_SCAN", BLUETOOTH_ADVERTISE: "android.permission.BLUETOOTH_ADVERTISE", ACCESS_MEDIA_LOCATION: "android.permission.ACCESS_MEDIA_LOCATION", ACCEPT_HANDOVER: "android.permission.ACCEPT_HANDOVER", ACTIVITY_RECOGNITION: "android.permission.ACTIVITY_RECOGNITION", ANSWER_PHONE_CALLS: "android.permission.ANSWER_PHONE_CALLS", READ_PHONE_NUMBERS: "android.permission.READ_PHONE_NUMBERS", UWB_RANGING: "android.permission.UWB_RANGING", POST_NOTIFICATIONS: "android.permission.POST_NOTIFICATIONS", NEARBY_WIFI_DEVICES: "android.permission.NEARBY_WIFI_DEVICES", ACCESS_LOCAL_NETWORK: "android.permission.ACCESS_LOCAL_NETWORK" });
  closure_4 = frozen1;
  class PermissionsAndroidImpl {
    constructor() {
      merged = Object.assign({ PERMISSIONS: null, RESULTS: null });
      merged[0] = closure_1_4;
      merged[1] = closure_1_3;
      return merged;
    }
    checkPermission(global) {
      warnResult = console.warn("\"PermissionsAndroid.checkPermission\" is deprecated. Use \"PermissionsAndroid.check\" instead");
      defaultResult = closure_1_2.default(closure_1_1.default, "PermissionsAndroid is not installed correctly.");
      _default = closure_1_1.default;
      return _default.checkPermission(global);
    }
    check(global) {
      try {
        tmp = closure_1_2;
        tmp2 = closure_1_1;
        _default = closure_1_2.default;
      } catch (e) {
        str = "PermissionsAndroid is not installed correctly.";
        _defaultResult = _default(tmp2.default, "PermissionsAndroid is not installed correctly.");
        _default2 = tmp2.default;
        tmp4 = global;
        return _default2.checkPermission(global);
      }
      return;
    }
    requestPermission(global, require) {
      return BUILTIN_58(function anon_0_requestPermission() { /* body not rendered: F8491 */ }, this, arguments);
    }
    request(global, require) {
      try {
        tmp2 = arguments;
        tmp = arguments;
        tmp3 = BUILTIN_58;
      } catch (e) {
        self = this;
        return tmp3(function anon_2_request() { /* body not rendered: F8492 */ }, this, tmp);
      }
      return;
    }
    requestMultiple(global) {
      defaultResult = closure_1_2.default(closure_1_1.default, "PermissionsAndroid is not installed correctly.");
      _default = closure_1_1.default;
      return _default.requestMultiplePermissions(global);
    }
  }
  const prototype = PermissionsAndroidImpl.prototype;
  const merged = Object.assign({ PERMISSIONS: null, RESULTS: null });
  merged[0] = frozen1;
  merged[1] = frozen;
  closure_5 = merged;
}
