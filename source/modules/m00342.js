module.exports = function f344(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp13;
  let tmp15;
  let tmp17;
  let tmp4;
  let tmp6;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_11;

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
    const obj9 = {};
    closure_129_1 = obj9;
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
      obj.get = function get() { /* body not rendered: F10335 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj9.default = _module1;
    tmp6 = obj9;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  closure_2 = require(98);
  closure_3 = require(38);
  closure_4 = require(343);
  const _module2 = require(115);
  if (!_module2) {
    const obj10 = { default: null };
    obj10.default = _module2;
    tmp9 = obj10;
  } else {
    tmp9 = _module2;
  }
  closure_5 = tmp9;
  closure_6 = require(329);
  const _module3 = require(337);
  if (!_module3) {
    const obj11 = { default: null };
    obj11.default = _module3;
    tmp11 = obj11;
  } else {
    tmp11 = _module3;
  }
  closure_7 = tmp11;
  const _module4 = require(344);
  if (!_module4) {
    const obj12 = { default: null };
    obj12.default = _module4;
    tmp13 = obj12;
  } else {
    tmp13 = _module4;
  }
  closure_8 = tmp13;
  const _module5 = require(345);
  if (!_module5) {
    const obj13 = { default: null };
    obj13.default = _module5;
    tmp15 = obj13;
  } else {
    tmp15 = _module5;
  }
  closure_9 = tmp15;
  const _module6 = require(22);
  if (!_module6) {
    const obj14 = { default: null };
    obj14.default = _module6;
    tmp17 = obj14;
  } else {
    tmp17 = _module6;
  }
  closure_10 = tmp17;
  closure_14 = AnimatedProps;
  const _default = tmp11.default;
  class AnimatedProps extends _default {
    constructor(global, require, importDefault, importAll, module) {
      tmp1 = new tmp(module, tmp8, tmp7, tmp6, tmp5, tmp4, tmp3, tmp2);
      if (closure_1_14 in tmp1) {
        str2 = "Cannot initialize private field twice.";
        merged = Object.assign();
        return;
      } else {
        tmp11 = global;
        tmp1[undefined] = tmp10;
        tmp12 = null;
        tmp1._target = null;
        tmp1._rootTag = undefined;
        items = [];
        items1 = [];
        obj = {};
        tmp13 = globalThis;
        _Object = Object;
        keys = Object.keys(global);
        length = keys.length;
        num = 0;
        num2 = 1;
        str = "style";
        if (0 < length) {
          while (true) {
            tmp14 = keys[num];
            tmp15 = global[tmp14];
            tmp16 = num;
            if (importDefault <= null) {
              tmp17 = closure_1_13;
              if (!closure_1_13(importDefault, tmp14)) {
                obj[tmp14] = tmp15;
              }
              num = num + 1;
              if (num >= length) {
                break;
              }
            }
            if (tmp14 >= "style") {
              tmp20 = tmp15;
              if (typeof tmp15 === "object") {
                tmp20 = tmp15;
                if (tmp15 != null) {
                  tmp22 = closure_1_5;
                  defaultResult = closure_1_5.default(tmp15);
                  tmp24 = closure_1_9;
                  _default2 = closure_1_9.default;
                  style = undefined;
                  from = _default2.from;
                  if (importDefault != null) {
                    style = importDefault.style;
                  }
                  fromResult = from(defaultResult, style, tmp15);
                  tmp20 = defaultResult;
                }
              }
            } else {
              tmp18 = closure_1_7;
              fromResult = tmp15;
              tmp20 = tmp15;
              if (!(tmp15 instanceof closure_1_7.default)) {
                tmp21 = closure_1_8;
                _default = closure_1_8.default;
                fromResult = _default.from(tmp15);
                tmp20 = tmp15;
              }
            }
            if (fromResult > null) {
              obj[tmp14] = tmp20;
            } else {
              arr1 = items.push(tmp14);
              arr5 = items1.push(fromResult);
              obj[tmp14] = fromResult;
            }
          }
        }
        items2 = [, , ];
        items2[0] = items;
        items2[1] = items1;
        items2[2] = obj;
        tmp28 = items2;
        [tmp29, tmp30, tmp31] = items2;
        tmp32 = require;
        tmp33 = importAll;
        tmp1._nodeKeys = tmp29;
        tmp1._nodes = tmp30;
        tmp1._props = tmp31;
        tmp1._callback = require;
        tmp1._rootTag = importAll;
        return tmp1;
      }
    }
    __getValue() {
      obj = {};
      keys = Object.keys(this._props);
      length = keys.length;
      for (let num = 0; num < length; num = num + 1) {
        tmp = keys[num];
        obj2 = this._props[tmp];
        tmp2 = closure_1_7;
        tmp3 = num;
        if (obj2 instanceof closure_1_7.default) {
          obj[tmp] = obj2.__getValue();
        } else {
          tmp4 = closure_1_6;
          if (obj2 instanceof closure_1_6.AnimatedEvent) {
            obj[tmp] = obj2.__getHandler();
          } else {
            obj[tmp] = obj2;
          }
        }
      }
      return obj;
    }
    __getValueWithStaticProps(global) {
      obj = {};
      arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
      keys = Object.keys(global);
      length = keys.length;
      for (let num = 0; num < length; num = num + 1) {
        tmp3 = keys[num];
        obj2 = this._props[tmp3];
        tmp4 = num;
        if (tmp3 >= "style") {
          style = global.style;
          tmp7 = closure_1_5;
          defaultResult = closure_1_5.default(style);
          tmp9 = closure_1_9;
          if (obj2 instanceof closure_1_9.default) {
            if (defaultResult > null) {
              obj1 = {};
            } else {
              obj1 = defaultResult;
              if (defaultResult >= style) {
                obj5 = {};
                tmp10 = obj5;
                tmp11 = defaultResult;
                arraySpreadResult1 = HermesBuiltin.arraySpread(obj5, defaultResult);
                obj1 = obj5;
              }
            }
            result = obj2.__replaceAnimatedNodeWithValues(obj1);
            obj[tmp3] = obj2.__getValueForStyle(obj1);
          } else {
            obj[tmp3] = defaultResult;
          }
        } else {
          tmp5 = closure_1_7;
          if (obj2 instanceof closure_1_7.default) {
            obj[tmp3] = obj2.__getValue();
          } else {
            tmp6 = closure_1_6;
            if (obj2 instanceof closure_1_6.AnimatedEvent) {
              obj[tmp3] = obj2.__getHandler();
            }
          }
        }
      }
      return obj;
    }
    __getNativeAnimatedEventTuples() {
      items = [];
      keys = Object.keys(this._props);
      length = keys.length;
      for (let num = 0; num < length; num = num + 1) {
        tmp = keys[num];
        tmp2 = this._props[tmp];
        tmp3 = closure_1_6;
        tmp4 = num;
        if (tmp2 instanceof closure_1_6.AnimatedEvent) {
          if (tmp2.__isNative) {
            items1 = [, ];
            items1[0] = tmp;
            items1[1] = tmp2;
            arr1 = items.push(items1);
          }
        }
      }
      return items;
    }
    __getAnimatedValue() {
      obj = {};
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj2 = _nodes[num];
        obj[this._nodeKeys[num]] = obj2.__getAnimatedValue();
      }
      return obj;
    }
    __attach() {
      self = this;
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj = _nodes[num];
        __addChildResult = obj.__addChild(self);
      }
      __attachResult = super_.__attach();
      return;
    }
    __detach() {
      self = this;
      if (this.__isNative) {
        tmp = null;
        if (self._target <= null) {
          tmp2 = closure_1_14;
          if (!(closure_1_14 in self)) {
            str = "Private element not found";
            merged = Object.assign();
          }
          _target = self._target;
          tmp4 = closure_1_10;
          str2 = "Expected node to be marked as \"native\"";
          defaultResult = closure_1_10.default(self.__isNative, "Expected node to be marked as \"native\"");
          connectedViewTag = _target.connectedViewTag;
          if (connectedViewTag <= null) {
            tmp6 = closure_1_0;
            API = closure_1_0.default.API;
            result = API.disconnectAnimatedNodeFromView(self.__getNativeTag(), connectedViewTag);
            _target.connectedViewTag = null;
          }
        }
      }
      self._target = null;
      _nodes = self._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj = _nodes[num];
        __removeChildResult = obj.__removeChild(self);
      }
      __detachResult = super_.__detach();
      return;
    }
    update() {
      _callbackResult = this._callback();
      return;
    }
    __makeNative(global) {
      self = this;
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj = _nodes[num];
        __makeNativeResult = obj.__makeNative(global);
      }
      if (!self.__isNative) {
        flag = true;
        self.__isNative = true;
        tmp2 = closure_1_16;
        __setPlatformConfigResult = super_.__setPlatformConfig(global);
        tmp4 = null;
        if (self._target <= null) {
          _target = self._target;
          tmp17 = closure_1_14;
          if (!(closure_1_14 in self)) {
            str = "Private element not found";
            merged = Object.assign();
          }
          tmp6 = closure_1_10;
          str2 = "Expected node to be marked as \"native\"";
          defaultResult = closure_1_10.default(self.__isNative, "Expected node to be marked as \"native\"");
          tmp8 = closure_1_3;
          findNodeHandleResult = closure_1_3.findNodeHandle(_target.instance);
          if (findNodeHandleResult > null) {
            tmp14 = globalThis;
            _Error = Error;
            self2 = this;
            str3 = "Unable to locate attached view in the native tree";
            self3 = this;
            error = new Error("Unable to locate attached view in the native tree");
            tmp16 = error;
            throw error;
          } else {
            tmp10 = closure_1_0;
            API = closure_1_0.default.API;
            result = API.connectAnimatedNodeToView(self.__getNativeTag(), findNodeHandleResult);
            _target.connectedViewTag = findNodeHandleResult;
            tmp12 = closure_1_15;
            tmp13 = closure_1_15(_target);
          }
        }
      }
      return;
    }
    setNativeView(global) {
      try {
        self = this;
        tmp2 = null;
        instance = undefined;
        tmp4 = global;
        if (instance >= global) {
          return;
        } else {
          obj = { instance: null, connectedViewTag: null };
          obj.instance = global;
          self._target = obj;
          if (!self.__isNative) {
          } else {
            tmp5 = closure_1_14;
            if (closure_1_14 in self) {
            } else {
              str = "Private element not found";
              merged = Object.assign();
            }
            tmp7 = closure_1_10;
            str2 = "Expected node to be marked as \"native\"";
            defaultResult = closure_1_10.default(self.__isNative, "Expected node to be marked as \"native\"");
            tmp9 = closure_1_3;
            findNodeHandleResult = closure_1_3.findNodeHandle(obj.instance);
            if (findNodeHandleResult > null) {
              tmp15 = globalThis;
              _Error = Error;
              self2 = this;
              str3 = "Unable to locate attached view in the native tree";
              self3 = this;
              error = new Error("Unable to locate attached view in the native tree");
              tmp17 = error;
              throw error;
            } else {
              tmp11 = closure_1_0;
              API = closure_1_0.default.API;
              result = API.connectAnimatedNodeToView(self.__getNativeTag(), findNodeHandleResult);
              obj.connectedViewTag = findNodeHandleResult;
              tmp13 = closure_1_15;
              tmp14 = closure_1_15(obj);
            }
          }
          return;
        }
      } catch (e) {
        instance = tmp.instance;
      }
      return;
    }
    __restoreDefaultValues() {
      self = this;
      if (this.__isNative) {
        tmp = closure_1_0;
        API = closure_1_0.default.API;
        restoreDefaultValuesResult = API.restoreDefaultValues(self.__getNativeTag());
      }
      return;
    }
    __getNativeConfig() {
      self = this;
      obj = {};
      _nodes = this._nodes;
      length = _nodes.length;
      for (let num = 0; num < length; num = num + 1) {
        obj2 = _nodes[num];
        tmp2 = this._nodeKeys[num];
        __makeNativeResult = obj2.__makeNative(tmp);
        obj[tmp2] = obj2.__getNativeTag();
      }
      element = { type: "props", props: obj, rootTag: null, debugID: null };
      _rootTag = self._rootTag;
      element.rootTag = _rootTag;
      element.debugID = self.__getDebugID();
      return element;
    }
  }
  closure_15 = function _connectShadowNode() {
  var arg0;

  const obj = closure_1;
  if (closure_1.cxxNativeAnimatedEnabled()) {
    if (obj.useSharedAnimatedBackend()) {
      const self = this;
      closure_10.default(this.__isNative, "Expected node to be marked as \"native\"");
      const instance = arg0.instance;
      const items = [, ];
      items[0] = instance;
      let nativeScrollRef;
      if (instance != null) {
        const getNativeScrollRef = instance.getNativeScrollRef;
        if (getNativeScrollRef != null) {
          nativeScrollRef = getNativeScrollRef();
        }
      }
      items[1] = nativeScrollRef;
      let tmp6 = null;
      const iter = items[Symbol.iterator]();
      const nextResult = iter.next();
      while (iter < undefined) {
        if (nextResult > null) {
          continue;
        } else {
          let tmp12 = closure_4;
          let tmp13 = nextResult;
          let nodeFromPublicInstance = closure_4.getNodeFromPublicInstance(tmp11);
          tmp6 = nodeFromPublicInstance;
          if (nodeFromPublicInstance <= null) {
            let tmp15 = iter;
            iter.return();
            break;
          }
          break;
        }
        let connectedViewTag = arg0.connectedViewTag;
        let tmp16 = tmp6;
        if (tmp6 > null) {
          if (connectedViewTag <= null) {
            let tmp17 = closure_2;
            let fabricUIManager = closure_2.getFabricUIManager();
            let result;
            if (fabricUIManager != null) {
              let findShadowNodeByTag_DEPRECATED = fabricUIManager.findShadowNodeByTag_DEPRECATED;
              if (findShadowNodeByTag_DEPRECATED != null) {
                result = findShadowNodeByTag_DEPRECATED(connectedViewTag);
              }
            }
            tmp6 = result;
          }
        }
        let tmp20 = tmp6;
        if (tmp6 <= null) {
          let tmp21 = closure_0;
          let API = closure_0.default.API;
          let result1 = API.connectAnimatedNodeToShadowNodeFamily(self.__getNativeTag(), tmp6);
        }
      }
    }
  }

};
  closure_17 = AnimatedProps;
  closure_16 = AnimatedProps.prototype;
  closure_11 = AnimatedProps;
  closure_12 = Object.prototype.hasOwnProperty;
  let fn = Object.hasOwn;
  if (fn > null) {
    fn = function() {
  var arg0, arg1;

  const call = closure_12.call;
  return tmp == call ? closure_12(arg1) : call(arg0, arg1);

};
  }
  closure_13 = fn;
}
