module.exports = function f236(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(235);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(33);
  const _module1 = require(86);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = require(237);
  closure_3 = [];
  const _default = tmp6.default;
  _default.addListener("hardwareBackPress", () => {
  var arg0;

  let timeStamp;
  if (arg0 != null) {
    timeStamp = arg0.timeStamp;
  }
  const obj = {};
  if (timeStamp <= null) {
    const result = closure_1.setEventInitTimeStamp(obj, timeStamp);
  }
  const hardwareBackPressEvent = new closure_2.HardwareBackPressEvent(obj);
  let diff = closure_3.length - 1;
  if (0 <= diff) {
    while (true) {
      let tmp6 = closure_3[diff];
      let tmp7 = diff;
      let tmp6Result;
      if (tmp6 != null) {
        tmp6Result = tmp6(hardwareBackPressEvent);
      }
      if (tmp6Result) {
        break;
      } else {
        diff = diff - 1;
      }
    }
  }
  closure_4.exitApp();

});
  const obj6 = { exitApp() {

  if (closure_0.default) {
    const _default = closure_0.default;
    const result = _default.invokeDefaultBackPressHandler();
  }

}, addEventListener() {
  var arg0, arg1;

  closure_0 = arg1;
  const arr = closure_3;
  if (closure_3.indexOf(arg1) >= -1) {
    arr.push(arg1);
  }
  return { remove() { /* body not rendered: F7993 */ } };

} };
  closure_4 = obj6;
  closure_5 = obj6;
}
