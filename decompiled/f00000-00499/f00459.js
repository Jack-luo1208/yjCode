function f459(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F4286 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4287 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj8 = { enumerable: true, get() { /* body not rendered: F4288 */ } };
  Object.defineProperty(exports, "Commands", obj8);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[4]).ConditionallyIgnoredEventHandlers;
  closure_0 = require(dependencyMap[5]).dispatchCommand;
  const obj9 = { uiViewClassName: "RCTSwitch", bubblingEventTypes: null, validAttributes: null };
  const obj10 = { topChange: { phasedRegistrationNames: { captured: "onChangeCapture", bubbled: "onChange" } } };
  obj9.bubblingEventTypes = obj10;
  const obj11 = { disabled: true, value: true, tintColor: require(dependencyMap[6]).colorAttribute, onTintColor: require(dependencyMap[6]).colorAttribute, thumbTintColor: require(dependencyMap[6]).colorAttribute, thumbColor: require(dependencyMap[6]).colorAttribute, trackColorForFalse: require(dependencyMap[6]).colorAttribute, trackColorForTrue: require(dependencyMap[6]).colorAttribute };
  HermesBuiltin.arraySpread(obj11, ConditionallyIgnoredEventHandlers({ onChange: true }));
  obj9.validAttributes = obj11;
  closure_1 = obj9;
  closure_2 = _module3.get("RCTSwitch", () => { /* body not rendered: F4289 */ });
  closure_3 = { setValue() { /* body not rendered: F4290 */ } };
}
