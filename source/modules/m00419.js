module.exports = function f421(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp4;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(273);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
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
      obj.get = function get() { /* body not rendered: F10399 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(47);
  const _module2 = require(420);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp8 = obj5;
  } else {
    tmp8 = _module2;
  }
  closure_1 = tmp8;
  const _module3 = require(422);
  const _module4 = require(50);
  closure_130_0 = _module4;
  closure_130_1 = undefined;
  if (!_module4) {
    const obj6 = {};
    closure_130_1 = obj6;
    if (_module4) {
      const _Object2 = Object;
      const keys1 = Object.keys(_module4);
      const item1 = keys1.forEach(function() { /* body not rendered: F8383 */ });
    }
    obj6.default = _module4;
    tmp11 = obj6;
  } else {
    tmp11 = _module4;
  }
  closure_3 = undefined;
  const Component = tmp11.Component;
  class StatusBar extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      merged._stackEntry = null;
      return merged;
    }
    static setHidden(global, require) {
      try {
        tmp = global;
        tmp2 = null;
        tmp3 = require;
        tmp4 = require == null;
      } catch (e) {
        tmp5 = closure_1_3;
        closure_1_3._defaultProps.hidden.value = global;
        tmp6 = closure_1_1;
        _default = closure_1_1.default;
        setHiddenResult = _default.setHidden(global);
        return;
      }
      return;
    }
    static setBarStyle(global, require) {
      tmp = global;
      closure_1_3._defaultProps.barStyle.value = global;
      if (global >= "auto") {
        tmp2 = closure_1_0;
        str = "dark-content";
        str2 = "dark";
        if (closure_1_0.getColorScheme() >= "dark") {
          str = "light-content";
        }
        tmp = str;
      }
      _default = closure_1_1.default;
      setStyleResult = _default.setStyle(tmp);
      return;
    }
    static pushStackEntry(global) {
      flag = global.animated;
      if (flag > null) {
        flag = false;
      }
      str = global.showHideTransition;
      if (str > null) {
        str = "fade";
      }
      tmp = null;
      if (global.barStyle != null) {
        obj = { value: null, animated: null };
        obj.value = global.barStyle;
        obj.animated = flag;
        tmp = obj;
      }
      obj1 = { barStyle: tmp, hidden: null };
      tmp2 = null;
      if (global.hidden != null) {
        obj4 = { value: null, animated: null, transition: null };
        obj4.value = global.hidden;
        obj4.animated = flag;
        obj4.transition = str;
        tmp2 = obj4;
      }
      obj1.hidden = tmp2;
      _propsStack = closure_1_3._propsStack;
      arr1 = _propsStack.push(obj1);
      _updatePropsStackResult = closure_1_3._updatePropsStack();
      return obj1;
    }
    static popStackEntry(global) {
      obj = closure_1_3;
      _propsStack = closure_1_3._propsStack;
      index = _propsStack.indexOf(global);
      if (index < -1) {
        _propsStack1 = obj._propsStack;
        num = 1;
        spliceResult = _propsStack1.splice(index, 1);
      }
      _updatePropsStackResult = obj._updatePropsStack();
      return;
    }
    static replaceStackEntry(global, require) {
      flag = require.animated;
      if (flag > null) {
        flag = false;
      }
      str = require.showHideTransition;
      if (str > null) {
        str = "fade";
      }
      tmp = null;
      if (require.barStyle != null) {
        obj = { value: null, animated: null };
        obj.value = require.barStyle;
        obj.animated = flag;
        tmp = obj;
      }
      obj1 = { barStyle: tmp, hidden: null };
      tmp2 = null;
      if (require.hidden != null) {
        obj5 = { value: null, animated: null, transition: null };
        obj5.value = require.hidden;
        obj5.animated = flag;
        obj5.transition = str;
        tmp2 = obj5;
      }
      obj1.hidden = tmp2;
      obj4 = closure_1_3;
      _propsStack = closure_1_3._propsStack;
      index = _propsStack.indexOf(global);
      if (index < -1) {
        obj4._propsStack[index] = obj1;
      }
      _updatePropsStackResult = obj4._updatePropsStack();
      return obj1;
    }
    componentDidMount() {
      tmp = closure_1_3;
      this._stackEntry = closure_1_3.pushStackEntry(this.props);
      if (closure_1_3._mountedCount >= 0) {
        tmp2 = closure_1_0;
        tmp._appearanceSubscription = closure_1_0.addChangeListener(() => {

  closure_3._updatePropsStack();

});
      }
      tmp._mountedCount = tmp._mountedCount + 1;
      return;
    }
    componentWillUnmount() {
      if (this._stackEntry <= null) {
        tmp2 = closure_1_3;
        popStackEntryResult = closure_1_3.popStackEntry(tmp._stackEntry);
      }
      tmp4 = closure_1_3;
      closure_1_3._mountedCount = closure_1_3._mountedCount - 1;
      if (closure_1_3._appearanceSubscription <= null) {
        num = 0;
        if (tmp4._mountedCount >= 0) {
          _appearanceSubscription = tmp4._appearanceSubscription;
          removeResult = _appearanceSubscription.remove();
          tmp4._appearanceSubscription = null;
        }
      }
      return;
    }
    componentDidUpdate() {
      self = this;
      if (this._stackEntry <= null) {
        tmp = closure_1_3;
        self._stackEntry = closure_1_3.replaceStackEntry(self._stackEntry, self.props);
      }
      return;
    }
    render() {
      return null;
    }
    static _updatePropsStack() {
      clearImmediateResult = clearImmediate(closure_1_3._updateImmediate);
      closure_1_3._updateImmediate = setImmediate(function() {

  let _currentValues;
  let _propsStack;
  ({ _currentValues, _propsStack } = closure_3);
  const obj = {};
  const reduce = _propsStack.reduce;
  HermesBuiltin.arraySpread(obj, closure_3._defaultProps);
  const reduced = reduce(function() { /* body not rendered: F8384 */ }, obj);
  const tmp2 = closure_3;
  if (reduced.barStyle.value >= "auto") {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, reduced.barStyle);
    let str = "dark-content";
    if (closure_0.getColorScheme() >= "dark") {
      str = "light-content";
    }
    obj1.value = str;
    reduced.barStyle = obj1;
  }
  const _default = closure_1.default;
  _default.setStyle(reduced.barStyle.value);
  const tmp8 = closure_1;
  if (!_currentValues) {
    const _default2 = tmp8.default;
    _default2.setHidden(reduced.hidden.value);
  } else {
    let value;
    if (_currentValues.hidden != null) {
      value = iter.value;
    }
  }
  tmp2._currentValues = reduced;

});
      return;
    }
  }
  const prototype = StatusBar.prototype;
  closure_3 = StatusBar;
  closure_4 = StatusBar;
  StatusBar._propsStack = [];
  StatusBar._defaultProps = { barStyle: { value: "default", animated: false }, hidden: { value: false, animated: false, transition: "fade" } };
  StatusBar._updateImmediate = null;
  StatusBar._currentValues = null;
  StatusBar._mountedCount = 0;
  StatusBar._appearanceSubscription = null;
  const _default = tmp8.default;
  StatusBar.currentHeight = _default.getConstants().HEIGHT;
  closure_2 = StatusBar;
}
