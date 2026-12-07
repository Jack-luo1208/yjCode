module.exports = function f420(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp16;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(229);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(404);
  if (!_module1) {
    const obj10 = { default: null };
    obj10.default = _module1;
    tmp6 = obj10;
  } else {
    tmp6 = _module1;
  }
  closure_0 = tmp6;
  const _module2 = require(419);
  if (!_module2) {
    const obj11 = { default: null };
    obj11.default = _module2;
    tmp8 = obj11;
  } else {
    tmp8 = _module2;
  }
  const _module3 = require(225);
  if (!_module3) {
    const obj12 = { default: null };
    obj12.default = _module3;
    tmp10 = obj12;
  } else {
    tmp10 = _module3;
  }
  closure_1 = tmp10;
  const _module4 = require(424);
  closure_2 = _module4;
  if (!_module4) {
    const obj13 = { default: null };
    obj13.default = _module4;
    tmp12 = obj13;
  } else {
    tmp12 = _module4;
  }
  closure_3 = tmp12;
  const _module5 = require(99);
  if (!_module5) {
    const obj14 = { default: null };
    obj14.default = _module5;
    tmp14 = obj14;
  } else {
    tmp14 = _module5;
  }
  closure_4 = tmp14;
  const _module6 = require(50);
  closure_5 = _module6;
  closure_129_0 = _module6;
  closure_129_1 = undefined;
  if (!_module6) {
    const obj15 = {};
    closure_129_1 = obj15;
    if (_module6) {
      const _Object = Object;
      const keys = Object.keys(_module6);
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
      obj.get = function get() { /* body not rendered: F10398 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj15.default = _module6;
    tmp16 = obj15;
  } else {
    tmp16 = _module6;
  }
  closure_6 = require(227);
  closure_7 = ["Idle", "Dragging", "Settling"];
  const Component = tmp16.Component;
  class DrawerLayoutAndroid extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      closure_0 = merged;
      merged._nativeRef = closure_5.createRef();
      merged.state = { drawerOpened: false };
      merged._onDrawerSlide = function _onDrawerSlide() { /* body not rendered: F8379 */ };
      merged._onDrawerOpen = function _onDrawerOpen() {

  closure_0.setState({ drawerOpened: true });
  const tmp = closure_0;
  if (closure_0.props.onDrawerOpen) {
    const props = tmp.props;
    props.onDrawerOpen();
  }

};
      merged._onDrawerClose = function _onDrawerClose() {

  closure_0.setState({ drawerOpened: false });
  const tmp = closure_0;
  if (closure_0.props.onDrawerClose) {
    const props = tmp.props;
    props.onDrawerClose();
  }

};
      merged._onDrawerStateChanged = function _onDrawerStateChanged() { /* body not rendered: F8382 */ };
      return merged;
    }
    render() {
      self = this;
      props = this.props;
      str = props.drawerBackgroundColor;
      if (str >= undefined) {
        str = "white";
      }
      ({ onDrawerStateChanged, onDrawerOpen, onDrawerClose } = props);
      renderNavigationView = props.renderNavigationView;
      arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ drawerBackgroundColor: 0, onDrawerStateChanged: 0, renderNavigationView: 0, onDrawerOpen: 0, onDrawerClose: 0 }));
      jsxResult1 = self.props.statusBarBackgroundColor != null;
      obj = closure_1_6;
      tmp4 = closure_1_1;
      obj1 = { style: null, pointerEvents: null, collapsable: false, children: null };
      tmp5 = closure_1_8;
      items = [, ];
      items[0] = closure_1_8.drawerSubview;
      items[1] = { width: self.props.drawerWidth, backgroundColor: str };
      obj1.style = items;
      str2 = "none";
      jsxs = closure_1_6.jsxs;
      _default = closure_1_1.default;
      if (self.state.drawerOpened) {
        str2 = "auto";
      }
      obj1.pointerEvents = str2;
      items1 = [, ];
      items1[0] = renderNavigationView();
      jsxResult = jsxResult1;
      if (jsxResult) {
        obj8 = { style: null };
        obj8.style = tmp5.drawerStatusBar;
        jsxResult = obj.jsx(tmp4.default, obj8);
      }
      items1[1] = jsxResult;
      obj1.children = items1;
      obj9 = { style: tmp5.mainSubview, collapsable: false, children: null };
      jsxsResult = jsxs(_default, obj1);
      jsxs2 = obj.jsxs;
      _default2 = tmp4.default;
      if (jsxResult1) {
        obj10 = { style: null };
        items2 = [, ];
        items2[0] = tmp5.statusBar;
        obj11 = { backgroundColor: null };
        obj11.backgroundColor = self.props.statusBarBackgroundColor;
        items2[1] = obj11;
        obj10.style = items2;
        jsxResult1 = obj.jsx(tmp4.default, obj10);
      }
      items3 = [, ];
      items3[0] = jsxResult1;
      items3[1] = self.props.children;
      obj9.children = items3;
      obj12 = {};
      jsxs2Result = jsxs2(_default2, obj9);
      jsxs3 = obj.jsxs;
      _default3 = closure_1_3.default;
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj12, arraySpreadResult);
      obj12.ref = self._nativeRef;
      obj12.drawerBackgroundColor = str;
      obj12.drawerWidth = self.props.drawerWidth;
      obj12.drawerPosition = self.props.drawerPosition;
      obj12.drawerLockMode = self.props.drawerLockMode;
      items4 = [, ];
      items4[0] = tmp5.base;
      items4[1] = self.props.style;
      obj12.style = items4;
      ({ _onDrawerSlide: obj7.onDrawerSlide, _onDrawerOpen: obj7.onDrawerOpen, _onDrawerClose: obj7.onDrawerClose, _onDrawerStateChanged: obj7.onDrawerStateChanged } = self);
      items5 = [, ];
      items5[0] = jsxs2Result;
      items5[1] = jsxsResult;
      obj12.children = items5;
      return jsxs3(_default3, obj12);
    }
    openDrawer() {
      Commands = closure_1_2.Commands;
      openDrawerResult = Commands.openDrawer(closure_1_4.default(this._nativeRef.current));
      return;
    }
    closeDrawer() {
      Commands = closure_1_2.Commands;
      closeDrawerResult = Commands.closeDrawer(closure_1_4.default(this._nativeRef.current));
      return;
    }
    blur() {
      defaultResult = closure_1_4.default(this._nativeRef.current);
      blurResult = defaultResult.blur();
      return;
    }
    focus() {
      defaultResult = closure_1_4.default(this._nativeRef.current);
      focusResult = defaultResult.focus();
      return;
    }
    measure(global) {
      defaultResult = closure_1_4.default(this._nativeRef.current);
      measureResult = defaultResult.measure(global);
      return;
    }
    measureInWindow(global) {
      defaultResult = closure_1_4.default(this._nativeRef.current);
      measureInWindowResult = defaultResult.measureInWindow(global);
      return;
    }
    measureLayout(global, require, importDefault) {
      defaultResult = closure_1_4.default(this._nativeRef.current);
      measureLayoutResult = defaultResult.measureLayout(global, require, importDefault);
      return;
    }
    setNativeProps(global) {
      defaultResult = closure_1_4.default(this._nativeRef.current);
      setNativePropsResult = defaultResult.setNativeProps(global);
      return;
    }
  }
  const prototype = DrawerLayoutAndroid.prototype;
  Object.defineProperty(DrawerLayoutAndroid, "positions", { get: function positions() { /* body not rendered: F4137 */ }, set: undefined });
  closure_10 = DrawerLayoutAndroid;
  const _default = tmp4.default;
  const obj16 = { base: { flex: 1, elevation: 16 }, mainSubview: { position: "absolute", top: 0, left: 0, right: 0, bottom: 0 }, drawerSubview: { position: "absolute", top: 0, bottom: 0 }, statusBar: { height: tmp8.default.currentHeight }, drawerStatusBar: { position: "absolute", top: 0, left: 0, right: 0, height: tmp8.default.currentHeight, backgroundColor: "rgba(0, 0, 0, 0.251)" } };
  closure_8 = _default.create(obj16);
  closure_9 = DrawerLayoutAndroid;
}
