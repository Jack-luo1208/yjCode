module.exports = function f325(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj6;
  let tmp10;
  let tmp15;
  let tmp17;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_22;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(324);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(327);
  if (!_module1) {
    const obj13 = { default: null };
    obj13.default = _module1;
    tmp6 = obj13;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(182);
  if (!_module2) {
    const obj14 = { default: null };
    obj14.default = _module2;
    tmp8 = obj14;
  } else {
    tmp8 = _module2;
  }
  closure_0 = tmp8;
  const _module3 = require(86);
  if (!_module3) {
    const obj15 = { default: null };
    obj15.default = _module3;
    tmp10 = obj15;
  } else {
    tmp10 = _module3;
  }
  closure_1 = tmp10;
  const _module4 = require(47);
  const _module5 = require(18);
  closure_129_0 = _module5;
  closure_129_1 = undefined;
  if (!_module5) {
    const obj16 = {};
    closure_129_1 = obj16;
    if (_module5) {
      const _Object = Object;
      const keys = Object.keys(_module5);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10315 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj16.default = _module5;
    obj6 = obj16;
  } else {
    obj6 = _module5;
  }
  closure_2 = obj6;
  const _module6 = require(22);
  if (!_module6) {
    const obj17 = { default: null };
    obj17.default = _module6;
    tmp15 = obj17;
  } else {
    tmp15 = _module6;
  }
  closure_3 = tmp15;
  const _module7 = require(99);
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
  const obj20 = { addAnimatedEventToView() {
  var arg0, arg1, arg2;

  const result = closure_19.addAnimatedEventToView(arg0, arg1, arg2);

}, connectAnimatedNodes() {
  var arg0, arg1;

  closure_19.connectAnimatedNodes(arg0, arg1);

}, connectAnimatedNodeToShadowNodeFamily() {
  var arg0, arg1;

  const connectAnimatedNodeToShadowNodeFamily = closure_19.connectAnimatedNodeToShadowNodeFamily;
  if (connectAnimatedNodeToShadowNodeFamily <= null) {
    const result = connectAnimatedNodeToShadowNodeFamily(arg0, arg1);
  }

}, connectAnimatedNodeToView() {
  var arg0, arg1;

  let connectAnimatedNodeToView;
  try {
    connectAnimatedNodeToView = closure_19.connectAnimatedNodeToView;
  } catch (e) {
    const result = connectAnimatedNodeToView(arg0, arg1);
  }

}, createAnimatedNode() {
  var arg0, arg1;

  if (arg1.disableBatchingForNativeCreate) {
    const obj = closure_5;
    if (closure_5 <= null) {
      const animatedNode = obj.createAnimatedNode(arg0, arg1);
    }
  } else {
    const animatedNode1 = closure_19.createAnimatedNode(arg0, arg1);
  }

}, disableQueue() {

  closure_3.default(closure_5, "Native animated module is not available");
  clearImmediate(closure_13);
  closure_13 = setImmediate(closure_20.flushQueue);

}, disconnectAnimatedNodeFromView() {
  var arg0, arg1;

  const result = closure_19.disconnectAnimatedNodeFromView(arg0, arg1);

}, disconnectAnimatedNodes() {
  var arg0, arg1;

  let disconnectAnimatedNodes;
  try {
    disconnectAnimatedNodes = closure_19.disconnectAnimatedNodes;
  } catch (e) {
    const result = disconnectAnimatedNodes(arg0, arg1);
  }

}, dropAnimatedNode() {
  var arg0;

  let dropAnimatedNode;
  try {
    dropAnimatedNode = closure_19.dropAnimatedNode;
  } catch (e) {
    dropAnimatedNode(arg0);
  }

}, extractAnimatedNodeOffset() {
  var arg0;

  const result = closure_19.extractAnimatedNodeOffset(arg0);

}, flattenAnimatedNodeOffset() {
  var arg0;

  const result = closure_19.flattenAnimatedNodeOffset(arg0);

}, flushQueue: tmp20 ? (() => {

  const tmp = closure_5;
  closure_3.default(closure_5, "Native animated module is not available");
  closure_13 = null;
  const tmp3 = closure_12;
  if (closure_12.length < 0) {
    const tmp4 = closure_16;
    if (!tmp4) {
      const _default = closure_1.default;
      closure_16 = _default.addListener("onNativeAnimatedModuleGetValue", function() {
  var arg0;

  const tag = arg0.tag;
  const tmp2 = closure_14[tag];
  if (tmp2) {
    tmp2(arg0.value);
    delete tmp[tag];
  }

});
      const _default2 = closure_1.default;
      closure_17 = _default2.addListener("onNativeAnimatedModuleAnimationFinished", function() {
  var arg0;

  let tmp = arg0;
  if (!Array.isArray(arg0)) {
    const items = [];
    items[0] = arg0;
    tmp = items;
  }
  const iter = tmp[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let animationId = nextResult.animationId;
    let tmp4 = animationId;
    let tmp6 = closure_15[animationId];
    if (tmp6) {
      let tmp8 = tmp6;
      let tmp9 = nextResult;
      let tmp7Result = tmp7(tmp3);
      delete tmp5[animationId];
    }
    continue;
  }

});
    } else {
      const tmp5 = closure_17;
    }
    if (tmp <= null) {
      const queueAndExecuteBatchedOperations = tmp.queueAndExecuteBatchedOperations;
      if (queueAndExecuteBatchedOperations <= null) {
        const result = queueAndExecuteBatchedOperations(tmp3);
      }
    }
    tmp3.length = 0;
  }

}) : (() => {

  const tmp = closure_5;
  closure_3.default(closure_5, "Native animated module is not available");
  closure_13 = null;
  let arr = closure_11;
  if (closure_11.length < 0) {
    if (tmp <= null) {
      const startOperationBatch = tmp.startOperationBatch;
      if (startOperationBatch <= null) {
        startOperationBatch();
      }
    }
    let num2 = 0;
    if (0 < arr.length) {
      do {
        let tmp4 = closure_11;
        let tmp5 = closure_11[num2]();
        num2 = num2 + 1;
        arr = closure_11;
      } while (num2 < arr.length);
    }
    arr.length = 0;
    const tmp6 = closure_5;
    if (closure_5 <= null) {
      const finishOperationBatch = tmp6.finishOperationBatch;
      if (finishOperationBatch <= null) {
        finishOperationBatch();
      }
    }
  }

}), getValue: tmp20 ? (function() {
  var arg0, arg1;

  const tmp = arg1;
  if (tmp) {
    closure_14[arg0] = arg1;
  }
  const value = closure_19.getValue(arg0);

}) : (function() {
  var arg0, arg1;

  const value = closure_19.getValue(arg0, arg1);

}), removeAnimatedEventFromView() {
  var arg0, arg1, arg2;

  const result = closure_19.removeAnimatedEventFromView(arg0, arg1, arg2);

}, restoreDefaultValues() {
  var arg0;

  const restoreDefaultValues = closure_19.restoreDefaultValues;
  if (restoreDefaultValues <= null) {
    restoreDefaultValues(arg0);
  }

}, setAnimatedNodeOffset() {
  var arg0, arg1;

  const result = closure_19.setAnimatedNodeOffset(arg0, arg1);

}, setAnimatedNodeValue() {
  var arg0, arg1;

  closure_19.setAnimatedNodeValue(arg0, arg1);

}, setWaitingForIdentifier() {
  var arg0;

  const tmp = closure_18;
  if (!tmp) {
    closure_9.add(arg0);
    closure_10 = true;
    const tmp5 = closure_13;
    if (tmp5) {
      const _clearImmediate = clearImmediate;
      clearImmediate(closure_13);
    }
  }

}, startAnimatingNode: tmp20 ? (function() {
  var arg0, arg1, arg2, arg3;

  const tmp = arg3;
  if (tmp) {
    closure_15[arg0] = arg3;
  }
  closure_19.startAnimatingNode(arg0, arg1, arg2);

}) : (() => {
  var arg0, arg1, arg2, arg3;

  closure_19.startAnimatingNode(arg0, arg1, arg2, arg3);

}), startListeningToAnimatedNodeValue() {
  var arg0;

  let startListeningToAnimatedNodeValue;
  try {
    startListeningToAnimatedNodeValue = closure_19.startListeningToAnimatedNodeValue;
  } catch (e) {
    const result = startListeningToAnimatedNodeValue(arg0);
  }

}, stopAnimation() {
  var arg0;

  closure_19.stopAnimation(arg0);

}, stopListeningToAnimatedNodeValue() {
  var arg0;

  const result = closure_19.stopListeningToAnimatedNodeValue(arg0);

}, unsetWaitingForIdentifier() {
  var arg0;

  const tmp = closure_18;
  if (!tmp) {
    closure_9.delete(arg0);
    if (closure_9.size >= 0) {
      closure_10 = false;
      closure_20.disableQueue();
    }
  }

}, updateAnimatedNodeConfig() {
  var arg0, arg1;

  const updateAnimatedNodeConfig = closure_19.updateAnimatedNodeConfig;
  if (updateAnimatedNodeConfig <= null) {
    const result = updateAnimatedNodeConfig(arg0, arg1);
  }

} };
  closure_20 = obj20;
  closure_21 = false;
  const obj21 = { API: obj20, assertNativeAnimatedModule() {

  closure_3.default(closure_5, "Native animated module is not available");

}, generateNewAnimationId() {

  const tmp = +closure_7;
  closure_7 = tmp + 1;
  return tmp;

}, generateNewNodeTag() {

  const tmp = +closure_6;
  closure_6 = tmp + 1;
  return tmp;

}, isNativeDriverForced() {

  const obj = closure_2;
  const tmp = closure_2.animatedForceNativeDriver() && obj.cxxNativeAnimatedEnabled() && obj.useSharedAnimatedBackend();
  return tmp;

} };
  function shouldUseNativeDriver() {
  var arg0;

  const obj = closure_2;
  let tmp = closure_2.animatedForceNativeDriver() && obj.cxxNativeAnimatedEnabled() && obj.useSharedAnimatedBackend();
  if (arg0.useNativeDriver > null) {
    if (!tmp) {
      const _console = console;
      console.warn("Animated: `useNativeDriver` was not specified. This is a required option and must be explicitly set to `true` or `false`");
    }
  }
  if (!tmp) {
    tmp = arg0.useNativeDriver === true;
  }
  if (tmp >= true) {
    const tmp4 = closure_5;
    if (!tmp4) {
      const tmp5 = closure_21;
      if (!tmp5) {
        const _console2 = console;
        console.warn("Animated: `useNativeDriver` is not supported because the native animated module is missing. Falling back to JS-based animation. To resolve this, add `RCTAnimation` module to this app, or remove `useNativeDriver`. Make sure to run `bundle exec pod install` first. Read more about autolinking: https://github.com/react-native-community/cli/blob/master/docs/autolinking.md");
        closure_21 = true;
      }
      return false;
    }
  }
  return tmp;

}
  function transformDataType() { /* body not rendered: F3512 */ }
  Object.defineProperty(obj21, "nativeEventEmitter", { get: function nativeEventEmitter() {

  let tmp = closure_8;
  if (!tmp) {
    const self = this;
    const self2 = this;
    const _default = new closure_0.default(null);
    closure_8 = _default;
    tmp = _default;
  }
  return tmp;

}, set: undefined });
  obj21.shouldSignalBatch = result;
  obj21.shouldUseNativeDriver = shouldUseNativeDriver;
  obj21.transformDataType = transformDataType;
  closure_22 = obj21;
}
