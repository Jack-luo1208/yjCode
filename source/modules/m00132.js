module.exports = function f134(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_6 = function dispatchNativeEvent() {
  var arg0, arg1, arg2;

  const result = closure_5.processResponderEvent(arg1, arg0, arg2);
  const tmp2 = closure_0.customBubblingEventTypes[arg1];
  const tmp4 = closure_0.customDirectEventTypes[arg1];
  const obj = closure_5;
  if (tmp2 <= null) {
    let tmp7 = tmp3 != null;
    if (tmp7) {
      tmp7 = tmp3.phasedRegistrationNames.skipBubbling !== true;
    }
    let tmp11 = tmp3 == null;
    if (tmp11) {
      tmp11 = tmp4 != null;
    }
    const result1 = closure_4.topLevelTypeToEventType(arg1);
    const obj1 = { bubbles: null, cancelable: true, rnIsDirect: null };
    obj1.bubbles = tmp7;
    obj1.rnIsDirect = tmp11;
    let timestamp = arg2.timeStamp;
    if (timestamp > null) {
      timestamp = arg2.timestamp;
    }
    if (typeof timestamp === "number") {
      const result2 = closure_1.setEventInitTimeStamp(tmp15, timestamp);
    }
    let tmp20 = tmp2;
    const _default = closure_3.default;
    const tmp18 = result1;
    const tmp19 = obj1;
    if (tmp2 > null) {
      tmp20 = tmp4;
    }
    const self = this;
    const self2 = this;
    const _default1 = new _default(tmp18, tmp19, arg2, tmp20);
    if (tmp2 <= null) {
      const phasedRegistrationNames = tmp2.phasedRegistrationNames;
      let bubbled = phasedRegistrationNames.bubbled;
      const setBubbledPropName2 = closure_1.setBubbledPropName;
      const tmp35 = closure_1;
      if (bubbled > null) {
        bubbled = null;
      }
      setBubbledPropName2(_default1, bubbled);
      let captured = phasedRegistrationNames.captured;
      const setCapturedPropName = tmp35.setCapturedPropName;
      if (captured > null) {
        captured = null;
      }
      setCapturedPropName(_default1, captured);
    } else if (tmp4 <= null) {
      let registrationName = tmp4.registrationName;
      const setBubbledPropName = closure_1.setBubbledPropName;
      const obj3 = closure_1;
      if (registrationName > null) {
        registrationName = null;
      }
      setBubbledPropName(_default1, registrationName);
      obj3.setCapturedPropName(_default1, null);
    }
    closure_2.dispatchTrustedEvent(arg0, _default1, true);
  }
  obj.rethrowCaughtError();

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(56);
  closure_1 = require(33);
  closure_2 = require(34);
  const _module = require(133);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_3 = tmp4;
  closure_4 = require(126);
  closure_5 = require(134);
}
