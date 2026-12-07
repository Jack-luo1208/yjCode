module.exports = function f366(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp13;
  let tmp15;
  let tmp17;
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(329);
  const _module1 = require(322);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  const _module2 = require(351);
  if (!_module2) {
    const obj9 = { default: null };
    obj9.default = _module2;
    tmp7 = obj9;
  } else {
    tmp7 = _module2;
  }
  const _module3 = require(348);
  if (!_module3) {
    const obj10 = { default: null };
    obj10.default = _module3;
    tmp9 = obj10;
  } else {
    tmp9 = _module3;
  }
  const _module4 = require(331);
  if (!_module4) {
    const obj11 = { default: null };
    obj11.default = _module4;
    tmp11 = obj11;
  } else {
    tmp11 = _module4;
  }
  const _module5 = require(337);
  if (!_module5) {
    const obj12 = { default: null };
    obj12.default = _module5;
    tmp13 = obj12;
  } else {
    tmp13 = _module5;
  }
  const _module6 = require(330);
  if (!_module6) {
    const obj13 = { default: null };
    obj13.default = _module6;
    tmp15 = obj13;
  } else {
    tmp15 = _module6;
  }
  const _module7 = require(338);
  if (!_module7) {
    const obj14 = { default: null };
    obj14.default = _module7;
    tmp17 = obj14;
  } else {
    tmp17 = _module7;
  }
  closure_0 = false;
  closure_1 = { start() { /* body not rendered: F3847 */ }, stop() { /* body not rendered: F3848 */ }, reset() { /* body not rendered: F3849 */ }, _startNativeLoop() { /* body not rendered: F3850 */ }, _isUsingNativeDriver() { /* body not rendered: F3851 */ } };
  closure_2 = function mockCompositeAnimation() { /* body not rendered: F3852 */ };
  closure_3 = { Value: tmp15.default, ValueXY: tmp17.default, Color: tmp9.default, Interpolation: tmp11.default, Node: tmp13.default, decay() {
  var arg0, arg1;

  return closure_1;

}, timing() {
  var arg0, arg1;

  closure_129_0 = arg1;
  closure_129_1 = arg0;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1);
  closure_0 = function() {
  var arg0;

  closure_1.setValue(closure_0.toValue);
  if (arg0 <= null) {
    arg0({ finished: true });
  }

};
  obj.start = function start() { /* body not rendered: F8207 */ };
  return obj;

}, spring() {
  var arg0, arg1;

  closure_129_0 = arg1;
  closure_129_1 = arg0;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1);
  closure_0 = () => {
  var arg0;

  closure_1.setValue(closure_0.toValue);
  if (arg0 <= null) {
    arg0({ finished: true });
  }

};
  obj.start = function start() { /* body not rendered: F8207 */ };
  return obj;

}, add: tmp5.default.add, subtract: tmp5.default.subtract, divide: tmp5.default.divide, multiply: tmp5.default.multiply, modulo: tmp5.default.modulo, diffClamp: tmp5.default.diffClamp, delay() {
  var arg0;

  return closure_1;

}, sequence() {
  var arg0;

  if (typeof closure_2 !== "function") {
    const merged = Object.assign();
  }
  closure_129_0 = arg0;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1);
  closure_0 = () => {
  var arg0;

  const item = closure_0.forEach(function() { /* body not rendered: F10353 */ });
  if (arg0 <= null) {
    arg0({ finished: true });
  }

};
  obj.start = function start() { /* body not rendered: F8207 */ };
  return obj;

}, parallel() {
  var arg0, arg1;

  if (typeof closure_2 !== "function") {
    const merged = Object.assign();
  }
  closure_129_0 = arg0;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1);
  closure_0 = () => {
  var arg0;

  const item = closure_0.forEach(function() { /* body not rendered: F10353 */ });
  if (arg0 <= null) {
    arg0({ finished: true });
  }

};
  obj.start = function start() { /* body not rendered: F8207 */ };
  return obj;

}, stagger() {
  var arg0, arg1;

  if (typeof closure_2 !== "function") {
    const merged = Object.assign();
  }
  closure_129_0 = arg1;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1);
  closure_0 = () => {
  var arg0;

  const item = closure_0.forEach(function() { /* body not rendered: F10353 */ });
  if (arg0 <= null) {
    arg0({ finished: true });
  }

};
  obj.start = function start() { /* body not rendered: F8207 */ };
  return obj;

}, loop() {
  var arg0;

  return closure_1;

}, event: tmp5.default.event, createAnimatedComponent: tmp7.default, attachNativeEvent: _module.attachNativeEventImpl, forkEvent: tmp5.default.forkEvent, unforkEvent: tmp5.default.unforkEvent, Event: _module.AnimatedEvent };
}
