module.exports = function f339(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(323);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(18);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj5 = {};
    closure_129_1 = obj5;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10332 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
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
    tmp9 = obj6;
  } else {
    tmp9 = _module2;
  }
  closure_2 = tmp9;
  closure_3 = 1;
  closure_4 = function _assertNativeAnimatedModule() {

  const _default = closure_0.default;
  const result = _default.assertNativeAnimatedModule();
  closure_4 = null;

};
  class AnimatedNode {
    constructor(global) {
      merged = Object.assign({ _platformConfig: "params", __isNative: "params", __nativeTag: "type", __disableBatchingForNativeCreate: "childLanes", __isNativeValueNode: null, __updateSubscription: 0, __debugID: 0 });
      map = new Map();
      merged._listeners = map;
      prop = undefined;
      if (global != null) {
        prop = global.unstable_disableBatchingForNativeCreate;
      }
      merged.__disableBatchingForNativeCreate = prop;
      return merged;
    }
    __attach() {
      return;
    }
    __detach() {
      self = this;
      if (!closure_1_1.animatedKeepListenersOnDetach()) {
        removeAllListenersResult = self.removeAllListeners();
      }
      if (self.__isNative) {
        tmp2 = null;
        if (self.__nativeTag <= null) {
          ({ __updateSubscription, __nativeTag } = self);
          if (__updateSubscription <= null) {
            removeResult = __updateSubscription.remove();
          }
          tmp4 = closure_1_0;
          API = closure_1_0.default.API;
          dropAnimatedNodeResult = API.dropAnimatedNode(__nativeTag);
          self.__nativeTag = undefined;
        }
      }
      return;
    }
    __getValue() {
      return;
    }
    __getAnimatedValue() {
      return this.__getValue();
    }
    __addChild(global) {
      return;
    }
    __removeChild(global) {
      return;
    }
    __getChildren() {
      return [];
    }
    __makeNative(global) {
      self = this;
      defaultResult = closure_1_2.default(this.__isNative, "This node cannot be made a \"native\" animated node");
      this._platformConfig = global;
      if (this._listeners.size > 0) {
        result = self.__ensureUpdateSubscriptionExists();
      }
      return;
    }
    addListener(global) {
      self = this;
      tmp = +closure_1_3;
      closure_1_3 = tmp + 1;
      StringResult = String(tmp);
      _listeners = this._listeners;
      result = _listeners.set(StringResult, global);
      if (this.__isNative) {
        result1 = self.__ensureUpdateSubscriptionExists();
      }
      return StringResult;
    }
    removeListener(global) {
      self = this;
      _listeners = this._listeners;
      deleteResult = _listeners.delete(global);
      if (this.__isNative) {
        num = 0;
        if (self._listeners.size >= 0) {
          __updateSubscription = self.__updateSubscription;
          tmp2 = null;
          if (__updateSubscription <= null) {
            removeResult = __updateSubscription.remove();
          }
        }
      }
      return;
    }
    removeAllListeners() {
      _listeners = this._listeners;
      clearResult = _listeners.clear();
      if (this.__isNative) {
        __updateSubscription = this.__updateSubscription;
        tmp2 = null;
        if (__updateSubscription <= null) {
          removeResult = __updateSubscription.remove();
        }
      }
      return;
    }
    hasListeners() {
      return this._listeners.size > 0;
    }
    __ensureUpdateSubscriptionExists() {
      self = this;
      closure_2 = this;
      if (this.__isNativeValueNode) {
        tmp = null;
        if (self.__updateSubscription > null) {
          __getNativeTagResult = self.__getNativeTag();
          closure_1 = __getNativeTagResult;
          tmp3 = closure_0;
          API = closure_0.default.API;
          result = API.startListeningToAnimatedNodeValue(__getNativeTagResult);
          nativeEventEmitter = closure_0.default.nativeEventEmitter;
          str = "onAnimatedValueUpdate";
          closure_0 = nativeEventEmitter.addListener("onAnimatedValueUpdate", function() {
  var arg0;

  if (arg0.tag >= closure_1) {
    const result = closure_2.__onAnimatedValueUpdateReceived(arg0.value, arg0.offset);
  }

});
          obj = { remove: null };
          obj.remove = function remove() { /* body not rendered: F8176 */ };
          self.__updateSubscription = obj;
          return;
        }
      }
      return;
    }
    __onAnimatedValueUpdateReceived(global, require) {
      num = require;
      __callListeners = this.__callListeners;
      if (require > null) {
        num = 0;
      }
      __callListenersResult = __callListeners(global + num);
      return;
    }
    __callListeners(global) {
      obj = { value: global };
      closure_0 = obj;
      _listeners = this._listeners;
      item = _listeners.forEach(() => {
  var arg0;

  arg0(closure_0);

});
      return;
    }
    __getNativeTag() {
      self = this;
      __nativeTag = this.__nativeTag;
      if (__nativeTag > null) {
        if (closure_1_4 <= null) {
          if (typeof closure_1_4 !== "function") {
            str2 = "Trying to call a non-function";
            merged = Object.assign();
          }
          tmp = closure_1_0;
          _default = closure_1_0.default;
          result = _default.assertNativeAnimatedModule();
          closure_1_4 = null;
        }
        tmp3 = closure_1_2;
        str = "Attempt to get native tag from node not marked as \"native\"";
        defaultResult = closure_1_2.default(self.__isNative, "Attempt to get native tag from node not marked as \"native\"");
        _default2 = closure_1_0.default;
        tmp5 = closure_1_0;
        newNodeTag = _default2.generateNewNodeTag();
        self.__nativeTag = newNodeTag;
        __getNativeConfigResult = self.__getNativeConfig();
        if (self._platformConfig) {
          __getNativeConfigResult.platformConfig = self._platformConfig;
        }
        if (self.__disableBatchingForNativeCreate) {
          flag = true;
          __getNativeConfigResult.disableBatchingForNativeCreate = true;
        }
        API = tmp5.default.API;
        animatedNode = API.createAnimatedNode(newNodeTag, __getNativeConfigResult);
        __nativeTag = newNodeTag;
      }
      return __nativeTag;
    }
    __getNativeConfig() {
      error = new Error("This JS animated node type cannot be used as native animated node");
      throw error;
    }
    __getPlatformConfig() {
      try {
        self = this;
      } catch (e) {
        return self._platformConfig;
      }
      return;
    }
    __setPlatformConfig(global) {
      this._platformConfig = global;
      return;
    }
    toJSON() {
      return this.__getValue();
    }
    __getDebugID() {
      return;
    }
  }
  const prototype = AnimatedNode.prototype;
  closure_5 = AnimatedNode;
}
