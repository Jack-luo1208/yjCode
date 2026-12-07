module.exports = function f417(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(47);
  const _module1 = require(367);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  const _module2 = require(50);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj4 = {};
    closure_129_1 = obj4;
    if (_module2) {
      const _Object = Object;
      const keys = Object.keys(_module2);
      const item = keys.forEach(() => {
  var arg0;

  try {
  } catch (e) {
    closure_0 = arg0;
    if (arg0 < "default") {
      const _Object = Object;
      let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
      const _Object2 = Object;
      const tmp5 = closure_1;
      if (!ownPropertyDescriptor.get) {
        const obj = { enumerable: true, get: null };
        obj.get = function get() { /* body not rendered: F10397 */ };
        ownPropertyDescriptor = obj;
      }
      defineProperty(tmp5, arg0, ownPropertyDescriptor);
    }
  }

});
    }
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_0 = require(227);
  closure_1 = tmp5.default.VirtualizedSectionList;
  const PureComponent = tmp7.PureComponent;
  class SectionList extends PureComponent {
    constructor() {
      merged = Object.assign(this, new.target);
      closure_129_0 = merged;
      merged._captureRef = function _captureRef() {
  var arg0;

  closure_0._wrapperListRef = arg0;

};
      return merged;
    }
    scrollToLocation(global) {
      if (this._wrapperListRef <= null) {
        tmp2 = global;
        _wrapperListRef = tmp._wrapperListRef;
        scrollToLocationResult = _wrapperListRef.scrollToLocation(global);
      }
      return;
    }
    recordInteraction() {
      _wrapperListRef = this._wrapperListRef;
      if (_wrapperListRef) {
        _wrapperListRef2 = this._wrapperListRef;
        _wrapperListRef = _wrapperListRef2.getListRef();
      }
      if (_wrapperListRef) {
        recordInteractionResult = _wrapperListRef.recordInteraction();
      }
      return;
    }
    flashScrollIndicators() {
      _wrapperListRef = this._wrapperListRef;
      if (_wrapperListRef) {
        _wrapperListRef2 = this._wrapperListRef;
        _wrapperListRef = _wrapperListRef2.getListRef();
      }
      if (_wrapperListRef) {
        result = _wrapperListRef.flashScrollIndicators();
      }
      return;
    }
    getScrollResponder() {
      _wrapperListRef = this._wrapperListRef;
      if (_wrapperListRef) {
        _wrapperListRef2 = this._wrapperListRef;
        _wrapperListRef = _wrapperListRef2.getListRef();
      }
      return _wrapperListRef ? _wrapperListRef.getScrollResponder() : undefined;
    }
    getScrollableNode() {
      _wrapperListRef = this._wrapperListRef;
      if (_wrapperListRef) {
        _wrapperListRef2 = this._wrapperListRef;
        _wrapperListRef = _wrapperListRef2.getListRef();
      }
      return _wrapperListRef ? _wrapperListRef.getScrollableNode() : undefined;
    }
    setNativeProps(global) {
      _wrapperListRef = this._wrapperListRef;
      if (_wrapperListRef) {
        _wrapperListRef2 = this._wrapperListRef;
        _wrapperListRef = _wrapperListRef2.getListRef();
      }
      if (_wrapperListRef) {
        tmp = global;
        setNativePropsResult = _wrapperListRef.setNativeProps(global);
      }
      return;
    }
    render() {
      props = this.props;
      flag = props.stickySectionHeadersEnabled;
      arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ stickySectionHeadersEnabled: 0 }));
      if (flag > null) {
        flag = false;
      }
      obj = {};
      jsx = closure_1_0.jsx;
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
      obj.stickySectionHeadersEnabled = flag;
      obj.ref = this._captureRef;
      obj.getItemCount = function getItemCount() { /* body not rendered: F8376 */ };
      obj.getItem = function getItem() { /* body not rendered: F8377 */ };
      return jsx(closure_1_1, obj);
    }
  }
  const prototype = SectionList.prototype;
  closure_3 = SectionList;
  closure_2 = SectionList;
}
