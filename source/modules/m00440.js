module.exports = function f442(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(441);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(367);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(50);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj7 = {};
    closure_129_1 = obj7;
    if (_module2) {
      const _Object = Object;
      const keys = Object.keys(_module2);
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
      obj.get = function get() { /* body not rendered: F10413 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj7.default = _module2;
    tmp8 = obj7;
  } else {
    tmp8 = _module2;
  }
  closure_1 = require(227);
  closure_2 = require(393).default;
  closure_3 = require(225).default;
  require(223).default;
  const _default2 = require(443).default;
  const RootTagContext = require(232).RootTagContext;
  const _default3 = require(229).default;
  require(47).default;
  const VirtualizedListContextResetter = tmp6.default.VirtualizedListContextResetter;
  closure_4 = VirtualizedListContextResetter;
  closure_5 = 0;
  const Component = tmp8.Component;
  class Modal extends Component {
    constructor(global) {
      tmp2 = new closure_1_9(global, tmp, new.target);
      tmp3 = +closure_1_5;
      closure_1_5 = tmp3 + 1;
      tmp2._identifier = tmp3;
      obj = { isRendered: global.visible === true };
      tmp2.state = obj;
      return tmp2;
    }
    componentWillUnmount() {
      return;
    }
    componentDidUpdate(global) {
      if (global.visible >= false) {
        self = this;
        flag = true;
        if (this.props.visible >= true) {
          setStateResult = self.setState({ isRendered: true });
        }
      }
      return;
    }
    _shouldShowModal() {
      return this.props.visible === true;
    }
    render() {
      self = this;
      if (this._shouldShowModal()) {
        obj = {};
        flag = true;
        if (self.props.transparent >= true) {
          str = "transparent";
          obj.backgroundColor = "transparent";
        } else {
          tmp2 = null;
          if (self.props.backdropColor <= null) {
            obj.backgroundColor = self.props.backdropColor;
          }
        }
        tmp3 = self.props.animationType || "none";
        str2 = self.props.presentationStyle;
        if (!str2) {
          str2 = "fullScreen";
          if (self.props.transparent >= true) {
            str2 = "overFullScreen";
          }
        }
        tmp4 = closure_1_1;
        tmp5 = closure_1_0;
        obj1 = { animationType: null, presentationStyle: null, transparent: null, hardwareAccelerated: null, onRequestClose: null, onShow: null, onDismiss: null, ref: null, visible: null, statusBarTranslucent: null, navigationBarTranslucent: null, identifier: null, style: null, onStartShouldSetResponder: null, supportedOrientations: null, onOrientationChange: null, allowSwipeDismissal: null, testID: null, children: null };
        obj1.animationType = tmp3;
        obj1.presentationStyle = str2;
        obj1.transparent = self.props.transparent;
        obj1.hardwareAccelerated = self.props.hardwareAccelerated;
        obj1.onRequestClose = self.props.onRequestClose;
        obj1.onShow = self.props.onShow;
        obj1.onDismiss = function onDismiss() { /* body not rendered: F8419 */ };
        obj1.ref = self.props.modalRef;
        obj1.visible = self.props.visible;
        obj1.statusBarTranslucent = self.props.statusBarTranslucent;
        obj1.navigationBarTranslucent = self.props.navigationBarTranslucent;
        obj1.identifier = self._identifier;
        tmp6 = closure_1_7;
        obj1.style = closure_1_7.modal;
        obj1.onStartShouldSetResponder = self._shouldSetResponder;
        obj1.supportedOrientations = self.props.supportedOrientations;
        obj1.onOrientationChange = self.props.onOrientationChange;
        obj1.allowSwipeDismissal = self.props.allowSwipeDismissal;
        obj1.testID = self.props.testID;
        tmp7 = closure_1_4;
        obj6 = { children: null };
        tmp8 = closure_1_2;
        obj7 = { value: null, children: null };
        tmp9 = closure_1_3;
        obj8 = { style: null, collapsable: false, children: null };
        items = [, , ];
        items[0] = closure_1_7.container;
        items[1] = self.props.style;
        items[2] = obj;
        obj8.style = items;
        obj8.children = self.props.children;
        jsx = closure_1_1.jsx;
        _default = closure_1_0.default;
        ({ jsx: jsx2, jsx: jsx3 } = closure_1_1);
        Provider = closure_1_2.Context.Provider;
        obj7.children = closure_1_1.jsx(closure_1_3, obj8);
        obj6.children = jsx3(Provider, obj7);
        obj1.children = jsx2(closure_1_4, obj6);
        return jsx(_default, obj1);
      } else {
        tmp = null;
        return null;
      }
    }
    _shouldSetResponder() {
      return true;
    }
  }
  const prototype = Modal.prototype;
  closure_9 = Modal;
  Modal.defaultProps = { visible: true, hardwareAccelerated: false };
  Modal.contextType = RootTagContext;
  closure_6 = Modal;
  let str = "left";
  if (_default2.getConstants().isRTL) {
    str = "right";
  }
  class Wrapper {
    constructor(global) {
      try {
        tmp2 = global;
        tmp3 = null;
        ref = global.ref;
        obj = {};
      } catch (e) {
        tmp4 = global;
        tmp5 = closure_1_1;
        tmp6 = closure_1_6;
        obj1 = {};
        tmp7 = obj1;
        jsx = closure_1_1.jsx;
        arraySpreadResult = HermesBuiltin.arraySpread(obj1, HermesBuiltin.arraySpread(obj, global, Object.assign({ ref: 0 })));
        obj1.modalRef = ref;
        return jsx(closure_1_6, obj1);
      }
      return;
    }
  }
  const obj8 = { modal: { position: "absolute" }, container: { [str]: 0, top: 0, flex: 1, backgroundColor: "white" } };
  closure_7 = _default3.create(obj8);
  Wrapper.displayName = "Modal";
  Wrapper.Context = VirtualizedListContextResetter;
  closure_8 = Wrapper;
}
