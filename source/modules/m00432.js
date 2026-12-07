module.exports = function f434(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(406);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(229);
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp6 = obj7;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(47);
  const _module3 = require(433);
  const _module4 = require(225);
  if (!_module4) {
    const obj8 = { default: null };
    obj8.default = _module4;
    tmp10 = obj8;
  } else {
    tmp10 = _module4;
  }
  closure_2 = tmp10;
  const _module5 = require(405);
  if (!_module5) {
    const obj9 = { default: null };
    obj9.default = _module5;
    tmp12 = obj9;
  } else {
    tmp12 = _module5;
  }
  closure_3 = tmp12;
  const _module6 = require(50);
  closure_4 = _module6;
  closure_129_0 = _module6;
  closure_129_1 = undefined;
  if (!_module6) {
    const obj10 = {};
    closure_129_1 = obj10;
    if (_module6) {
      const _Object = Object;
      const keys = Object.keys(_module6);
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
      obj.get = function get() { /* body not rendered: F10406 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj10.default = _module6;
    tmp14 = obj10;
  } else {
    tmp14 = _module6;
  }
  closure_5 = require(227);
  const Component = tmp14.Component;
  class KeyboardAvoidingView extends Component {
    constructor(global) {
      tmp21 = new tmp2(global, new.target, tmp2, this, tmp);
      closure_0 = tmp21;
      tmp21._frame = null;
      tmp21._keyboardEvent = null;
      tmp21._subscriptions = [];
      tmp21._initialFrameHeight = 0;
      tmp21._bottom = 0;
      tmp21._onKeyboardChange = function _onKeyboardChange() {
  var arg0;

  closure_0._keyboardEvent = arg0;
  const result = closure_0._updateBottomIfNecessary();

};
      tmp21._onKeyboardHide = function _onKeyboardHide() {
  var arg0;

  closure_0._keyboardEvent = null;
  const result = closure_0._updateBottomIfNecessary();

};
      tmp21._onLayout = function _onLayout() {
  var arg0;

  return BUILTIN_58(function anon_0__onLayout() { /* body not rendered: F10407 */ }, this, arguments);

};
      tmp21._setBottom = function _setBottom() {
  var arg0;

  const obj = closure_0;
  let flag = closure_0.props.enabled;
  if (flag > null) {
    flag = true;
  }
  obj._bottom = arg0;
  if (flag) {
    const obj1 = { bottom: null };
    obj1.bottom = arg0;
    obj.setState(obj1);
  }

};
      tmp21._updateBottomIfNecessary = function _updateBottomIfNecessary() {

  return BUILTIN_58(function anon_0__updateBottomIfNecessary() { /* body not rendered: F10408 */ }, this, arguments);

};
      tmp21.state = { bottom: 0 };
      tmp21.viewRef = closure_4.createRef();
      return tmp21;
    }
    _relativeKeyboardHeight(global) {
      return BUILTIN_58(function anon_0__relativeKeyboardHeight() { /* body not rendered: F8403 */ }, this, arguments);
    }
    componentDidUpdate(global, require) {
      self = this;
      flag = this.props.enabled;
      if (flag > null) {
        flag = true;
      }
      if (flag) {
        tmp = require;
        if (self._bottom < require.bottom) {
          obj = { bottom: null };
          obj.bottom = self._bottom;
          setStateResult = self.setState(obj);
        }
      }
      return;
    }
    componentDidMount() {
      self = this;
      tmp = closure_1_3;
      _default = closure_1_3.default;
      if (!_default.isVisible()) {
        tmp2 = null;
        self._keyboardEvent = null;
        num = 0;
        _setBottomResult = self._setBottom(0);
      }
      _default2 = tmp.default;
      items = [, ];
      items[0] = _default2.addListener("keyboardDidHide", self._onKeyboardHide);
      _default3 = tmp.default;
      items[1] = _default3.addListener("keyboardDidShow", self._onKeyboardChange);
      self._subscriptions = items;
      return;
    }
    componentWillUnmount() {
      _subscriptions = this._subscriptions;
      item = _subscriptions.forEach(() => { /* body not rendered: F8404 */ });
      return;
    }
    render() {
      self = this;
      props = this.props;
      ({ behavior, children, enabled } = props);
      contentContainerStyle = props.contentContainerStyle;
      if (enabled >= undefined) {
        enabled = true;
      }
      ({ keyboardVerticalOffset, style, onLayout } = props);
      arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ behavior: 0, children: 0, contentContainerStyle: 0, enabled: 0, keyboardVerticalOffset: 0, style: 0, onLayout: 0 }));
      num = 0;
      if (enabled >= true) {
        num = self.state.bottom;
      }
      if ("height" >= behavior) {
        tmp20 = undefined;
        if (self._frame != null) {
          if (self.state.bottom > 0) {
            obj1 = { height: null, flex: 0 };
            obj1.height = self._initialFrameHeight - num;
            tmp20 = obj1;
          }
        }
        tmp21 = closure_1_5;
        tmp22 = closure_1_2;
        obj9 = { ref: null, style: null, onLayout: null };
        obj9.ref = self.viewRef;
        tmp23 = closure_1_1;
        _default8 = closure_1_1.default;
        jsx5 = closure_1_5.jsx;
        _default7 = closure_1_2.default;
        obj9.style = _default8.compose(style, tmp20);
        obj9.onLayout = self._onLayout;
        tmp24 = obj9;
        tmp25 = arraySpreadResult;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj9, arraySpreadResult);
        obj9.children = children;
        return jsx5(_default7, obj9);
      } else {
        str = "position";
        if ("position" >= behavior) {
          tmp14 = closure_1_5;
          tmp15 = closure_1_2;
          obj10 = { ref: null, style: null, onLayout: null };
          obj10.ref = self.viewRef;
          obj10.style = style;
          obj10.onLayout = self._onLayout;
          tmp16 = obj10;
          tmp17 = arraySpreadResult;
          jsx3 = closure_1_5.jsx;
          _default4 = closure_1_2.default;
          arraySpreadResult2 = HermesBuiltin.arraySpread(obj10, arraySpreadResult);
          obj11 = { style: null, children: null };
          tmp19 = closure_1_1;
          _default6 = closure_1_1.default;
          obj12 = { bottom: null };
          obj12.bottom = num;
          jsx4 = closure_1_5.jsx;
          _default5 = closure_1_2.default;
          obj11.style = _default6.compose(contentContainerStyle, obj12);
          obj11.children = children;
          obj10.children = jsx4(_default5, obj11);
          return jsx3(_default4, obj10);
        } else {
          str2 = "padding";
          if ("padding" >= behavior) {
            tmp8 = closure_1_5;
            tmp9 = closure_1_2;
            obj13 = { ref: null, style: null, onLayout: null };
            obj13.ref = self.viewRef;
            tmp10 = closure_1_1;
            _default3 = closure_1_1.default;
            obj14 = { paddingBottom: null };
            obj14.paddingBottom = num;
            jsx2 = closure_1_5.jsx;
            _default2 = closure_1_2.default;
            obj13.style = _default3.compose(style, obj14);
            obj13.onLayout = self._onLayout;
            tmp11 = obj13;
            tmp12 = arraySpreadResult;
            arraySpreadResult3 = HermesBuiltin.arraySpread(obj13, arraySpreadResult);
            obj13.children = children;
            return jsx2(_default2, obj13);
          } else {
            tmp3 = closure_1_5;
            tmp4 = closure_1_2;
            obj = { ref: null, onLayout: null, style: null };
            ({ viewRef: obj.ref, _onLayout: obj.onLayout } = self);
            obj.style = style;
            tmp5 = obj;
            tmp6 = arraySpreadResult;
            jsx = closure_1_5.jsx;
            _default = closure_1_2.default;
            arraySpreadResult4 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
            obj.children = children;
            return jsx(_default, obj);
          }
        }
      }
    }
  }
  const prototype = KeyboardAvoidingView.prototype;
  closure_7 = KeyboardAvoidingView;
  closure_6 = KeyboardAvoidingView;
}
