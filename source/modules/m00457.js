module.exports = function f459(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj8 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "Commands", obj8);
  const _module = require(111);
  const _module1 = require(305);
  const _module2 = require(50);
  const _module3 = require(59);
  const ConditionallyIgnoredEventHandlers = require(110).ConditionallyIgnoredEventHandlers;
  closure_0 = require(38).dispatchCommand;
  const obj9 = { uiViewClassName: "RCTSwitch", bubblingEventTypes: null, validAttributes: null };
  const obj10 = { topChange: { phasedRegistrationNames: { captured: "onChangeCapture", bubbled: "onChange" } } };
  obj9.bubblingEventTypes = obj10;
  const obj11 = { disabled: true, value: true, tintColor: require(67).colorAttribute, onTintColor: require(67).colorAttribute, thumbTintColor: require(67).colorAttribute, thumbColor: require(67).colorAttribute, trackColorForFalse: require(67).colorAttribute, trackColorForTrue: require(67).colorAttribute };
  HermesBuiltin.arraySpread(obj11, ConditionallyIgnoredEventHandlers({ onChange: true }));
  obj9.validAttributes = obj11;
  closure_1 = obj9;
  closure_2 = _module3.get("RCTSwitch", () => {

  return closure_1;

});
  closure_3 = { setValue() {
  var arg0, arg1;

  const items = [];
  items[0] = arg1;
  closure_0(arg0, "setValue", items);

} };
}
