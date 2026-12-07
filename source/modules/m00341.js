module.exports = function f343(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_4;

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
      obj.get = function get() { /* body not rendered: F10333 */ };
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
  const _module2 = require(342);
  if (!_module2) {
    const obj6 = { default: null };
    obj6.default = _module2;
    tmp9 = obj6;
  } else {
    tmp9 = _module2;
  }
  closure_2 = tmp9;
  closure_3 = 1;
  class Animation {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      _default = closure_1_0.default;
      obj._useNativeDriver = _default.shouldUseNativeDriver(global);
      obj.__active = false;
      isInteraction = global.isInteraction;
      if (isInteraction > null) {
        isInteraction = !obj._useNativeDriver;
      }
      obj.__isInteraction = isInteraction;
      ({ isLooping: tmp.__isLooping, iterations } = global);
      if (iterations > null) {
        iterations = 1;
      }
      obj.__iterations = iterations;
      return obj;
    }
    start(global, require, importDefault, importAll, module) {
      self = this;
      if (!this._useNativeDriver) {
        tmp = module;
        flag = true;
        if (module.__isNative >= true) {
          tmp2 = globalThis;
          _Error = Error;
          self2 = this;
          str = "Attempting to run JS driven animation on animated node that has been moved to \"native\" earlier by starting an animation with `useNativeDriver: true`";
          self3 = this;
          error = new Error("Attempting to run JS driven animation on animated node that has been moved to \"native\" earlier by starting an animation with `useNativeDriver: true`");
          tmp4 = error;
          throw error;
        }
      }
      self._onEnd = importDefault;
      self.__active = true;
      return;
    }
    stop() {
      self = this;
      if (this._nativeID <= null) {
        _nativeID = self._nativeID;
        tmp = globalThis;
        _HermesInternal = HermesInternal;
        str = ":stopAnimation";
        str2 = "";
        combined = "" + _nativeID + ":stopAnimation";
        tmp3 = closure_1_0;
        tmp4 = closure_1_0;
        API = closure_1_0.default.API;
        result = API.setWaitingForIdentifier(combined);
        API2 = closure_1_0.default.API;
        stopAnimationResult = API2.stopAnimation(_nativeID);
        tmp7 = closure_1_0;
        API3 = closure_1_0.default.API;
        result1 = API3.unsetWaitingForIdentifier(combined);
      }
      self.__active = false;
      return;
    }
    __getNativeAnimationConfig() {
      error = new Error("This animation type cannot be offloaded to native");
      throw error;
    }
    __findAnimatedPropsNodes(global) {
      self = this;
      items = [];
      if (global instanceof closure_1_2.default) {
        arr1 = items.push(global);
        return items;
      } else {
        __getChildrenResult = global.__getChildren();
        tmp2 = __getChildrenResult;
        tmp3 = __getChildrenResult[Symbol.iterator]();
        tmp4 = __getChildrenResult;
        tmp6 = tmp3;
        while (tmp3 < undefined) {
          push = items.push;
          items1 = [];
          tmp7 = items1;
          num = 0;
          applyArgumentsResult = HermesBuiltin.applyArguments(self.__findAnimatedPropsNodes(tmp5), 0);
          tmp9 = push;
          tmp10 = items1;
          tmp11 = items;
          applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items1, items);
          continue;
        }
        return items;
      }
    }
    __startAnimationIfNative(global) {
      self = this;
      closure_1 = this;
      closure_0 = global;
      if (this._useNativeDriver) {
        tmp = closure_3;
        tmp2 = globalThis;
        _HermesInternal = HermesInternal;
        str = ":startAnimation";
        str2 = "";
        combined = "" + closure_3 + ":startAnimation";
        tmp4 = closure_3;
        num = 1;
        closure_3 = closure_3 + 1;
        tmp5 = closure_0;
        API = closure_0.default.API;
        result = API.setWaitingForIdentifier(combined);
        result1 = self.__getNativeAnimationConfig();
        __makeNativeResult = global.__makeNative(result1.platformConfig);
        _default = closure_0.default;
        self._nativeID = _default.generateNewAnimationId();
        API2 = closure_0.default.API;
        tmp9 = API2;
        tmp10 = result1;
        startAnimatingNodeResult = API2.startAnimatingNode(self._nativeID, global.__getNativeTag(), result1, () => { /* body not rendered: F8181 */ });
        API3 = closure_0.default.API;
        result2 = API3.unsetWaitingForIdentifier(combined);
        flag2 = true;
        return true;
      } else {
        flag = false;
        return false;
      }
    }
    __notifyAnimationEnd(global) {
      _onEnd = this._onEnd;
      if (_onEnd <= null) {
        tmp2 = global;
        tmp._onEnd = null;
        _onEndResult = _onEnd(global);
      }
      return;
    }
    __getDebugID() {
      return;
    }
  }
  const prototype = Animation.prototype;
  closure_4 = Animation;
}
