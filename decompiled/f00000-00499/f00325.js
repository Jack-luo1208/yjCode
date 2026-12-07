function f325(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj6;
  let tmp10;
  let tmp15;
  let tmp17;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() { /* body not rendered: F3513 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj13 = { default: null };
    obj13.default = _module1;
    tmp6 = obj13;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj14 = { default: null };
    obj14.default = _module2;
    tmp8 = obj14;
  } else {
    tmp8 = _module2;
  }
  closure_0 = tmp8;
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj15 = { default: null };
    obj15.default = _module3;
    tmp10 = obj15;
  } else {
    tmp10 = _module3;
  }
  closure_1 = tmp10;
  const _module4 = require(dependencyMap[4]);
  const _module5 = require(dependencyMap[5]);
  closure_129_0 = _module5;
  closure_129_1 = undefined;
  if (!_module5) {
    const obj16 = {};
    closure_129_1 = obj16;
    if (_module5) {
      const _Object = Object;
      const keys = Object.keys(_module5);
      const item = keys.forEach(() => { /* body not rendered: F8139 */ });
    }
    obj16.default = _module5;
    obj6 = obj16;
  } else {
    obj6 = _module5;
  }
  closure_2 = obj6;
  const _module6 = require(dependencyMap[6]);
  if (!_module6) {
    const obj17 = { default: null };
    obj17.default = _module6;
    tmp15 = obj17;
  } else {
    tmp15 = _module6;
  }
  closure_3 = tmp15;
  const _module7 = require(dependencyMap[7]);
  if (!_module7) {
    const obj18 = { default: null };
    obj18.default = _module7;
    tmp17 = obj18;
  } else {
    tmp17 = _module7;
  }
  closure_4 = tmp17;
  let _default = tmp4.default;
  if (_default > null) {
    _default = tmp6.default;
  }
  closure_5 = _default;
  closure_6 = 1;
  closure_7 = 1;
  closure_9 = new Set();
  closure_10 = false;
  closure_11 = [];
  closure_12 = [];
  let prop;
  const set = new Set();
  if (_default != null) {
    prop = _default.queueAndExecuteBatchedOperations;
  }
  const tmp20 = prop != null && !obj6.cxxNativeAnimatedEnabled();
  closure_13 = null;
  closure_14 = {};
  closure_15 = {};
  closure_16 = null;
  closure_17 = null;
  const result = obj6.cxxNativeAnimatedEnabled();
  closure_18 = result;
  const items = ["createAnimatedNode", "updateAnimatedNodeConfig", "getValue", "startListeningToAnimatedNodeValue", "stopListeningToAnimatedNodeValue", "connectAnimatedNodes", "disconnectAnimatedNodes", "startAnimatingNode", "stopAnimation", "setAnimatedNodeValue", "setAnimatedNodeOffset", "flattenAnimatedNodeOffset", "extractAnimatedNodeOffset", "connectAnimatedNodeToView", "disconnectAnimatedNodeFromView", "restoreDefaultValues", "dropAnimatedNode", "addAnimatedEventToView", "removeAnimatedEventFromView", "addListener", "removeListener"];
  if (obj6.cxxNativeAnimatedEnabled()) {
    if (obj6.useSharedAnimatedBackend()) {
      let prop1;
      if (_default != null) {
        prop1 = _default.connectAnimatedNodeToShadowNodeFamily;
      }
      if (prop1 <= null) {
        items.push("connectAnimatedNodeToShadowNodeFamily");
      }
    }
  }
  const obj19 = {};
  if (tmp20) {
    let num3 = 0;
    let num4 = 0;
    if (0 < items.length) {
      do {
        closure_131_0 = num3 + 1;
        obj19[items[num3]] = function() { /* body not rendered: F10316 */ };
        num3 = num4 + 1;
        num4 = num3;
      } while (num3 < items.length);
    }
  } else {
    let num = 0;
    let num2 = 0;
    if (0 < items.length) {
      do {
        let tmp25 = items[num];
        closure_130_0 = tmp25;
        obj19[tmp25] = function() { /* body not rendered: F10317 */ };
        num = num2 + 1;
        num2 = num;
      } while (num < items.length);
    }
  }
  closure_19 = obj19;
  const obj20 = { addAnimatedEventToView() { /* body not rendered: F3514 */ }, connectAnimatedNodes() { /* body not rendered: F3515 */ }, connectAnimatedNodeToShadowNodeFamily() { /* body not rendered: F3516 */ }, connectAnimatedNodeToView() { /* body not rendered: F3517 */ }, createAnimatedNode() { /* body not rendered: F3518 */ }, disableQueue() { /* body not rendered: F3519 */ }, disconnectAnimatedNodeFromView() { /* body not rendered: F3520 */ }, disconnectAnimatedNodes() { /* body not rendered: F3521 */ }, dropAnimatedNode() { /* body not rendered: F3522 */ }, extractAnimatedNodeOffset() { /* body not rendered: F3523 */ }, flattenAnimatedNodeOffset() { /* body not rendered: F3524 */ }, flushQueue: tmp20 ? (() => { /* body not rendered: F3525 */ }) : (() => { /* body not rendered: F3526 */ }), getValue: tmp20 ? (function() { /* body not rendered: F3527 */ }) : (function() { /* body not rendered: F3528 */ }), removeAnimatedEventFromView() { /* body not rendered: F3529 */ }, restoreDefaultValues() { /* body not rendered: F3530 */ }, setAnimatedNodeOffset() { /* body not rendered: F3531 */ }, setAnimatedNodeValue() { /* body not rendered: F3532 */ }, setWaitingForIdentifier() { /* body not rendered: F3533 */ }, startAnimatingNode: tmp20 ? (function() { /* body not rendered: F3534 */ }) : (() => { /* body not rendered: F3535 */ }), startListeningToAnimatedNodeValue() { /* body not rendered: F3536 */ }, stopAnimation() { /* body not rendered: F3537 */ }, stopListeningToAnimatedNodeValue() { /* body not rendered: F3538 */ }, unsetWaitingForIdentifier() { /* body not rendered: F3539 */ }, updateAnimatedNodeConfig() { /* body not rendered: F3540 */ } };
  closure_20 = obj20;
  closure_21 = false;
  const obj21 = { API: obj20, assertNativeAnimatedModule() { /* body not rendered: F3509 */ }, generateNewAnimationId() { /* body not rendered: F3508 */ }, generateNewNodeTag() { /* body not rendered: F3507 */ }, isNativeDriverForced() { /* body not rendered: F3510 */ } };
  function shouldUseNativeDriver() { /* body not rendered: F3511 */ }
  function transformDataType() { /* body not rendered: F3512 */ }
  Object.defineProperty(obj21, "nativeEventEmitter", { get: function nativeEventEmitter() { /* body not rendered: F3541 */ }, set: undefined });
  obj21.shouldSignalBatch = result;
  obj21.shouldUseNativeDriver = shouldUseNativeDriver;
  obj21.transformDataType = transformDataType;
  closure_22 = obj21;
}
