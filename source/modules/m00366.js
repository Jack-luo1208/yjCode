module.exports = function f368(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp13;
  let tmp4;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_11;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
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
      obj.get = function get() { /* body not rendered: F10354 */ };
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
  const _module1 = require(225);
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp7 = obj7;
  } else {
    tmp7 = _module1;
  }
  closure_1 = tmp7;
  const _module2 = require(367);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp9 = obj8;
  } else {
    tmp9 = _module2;
  }
  const _module3 = require(382);
  if (!_module3) {
    const obj9 = { default: null };
    obj9.default = _module3;
    tmp11 = obj9;
  } else {
    tmp11 = _module3;
  }
  closure_2 = tmp11;
  const _module4 = require(50);
  closure_130_0 = _module4;
  closure_130_1 = undefined;
  if (!_module4) {
    const obj10 = {};
    closure_130_1 = obj10;
    if (_module4) {
      const _Object2 = Object;
      const keys1 = Object.keys(_module4);
      const item1 = keys1.forEach(() => { /* body not rendered: F8211 */ });
    }
    obj10.default = _module4;
    tmp13 = obj10;
  } else {
    tmp13 = _module4;
  }
  closure_3 = tmp13;
  closure_4 = require(227);
  const _default = require(229).default;
  closure_5 = _default;
  closure_6 = require(114).default;
  require(47).default;
  closure_7 = require(22);
  closure_8 = tmp9.default.VirtualizedList;
  closure_9 = tmp9.default.keyExtractor;
  const PureComponent = tmp13.PureComponent;
  class FlatList extends PureComponent {
    constructor(global) {
      closure_0 = undefined;
      tmp1 = new tmp(global, tmp2, new.target, tmp, this, undefined);
      closure_0 = tmp1;
      closure_129_0 = tmp1;
      tmp1._virtualizedListPairs = [];
      tmp1._captureRef = function _captureRef() {
  var arg0;

  closure_0._listRef = arg0;

};
      tmp1._getItem = function _getItem() {
  var arg0, arg1;

  let num = closure_0.props.numColumns;
  if (num > null) {
    num = 1;
  }
  if (num > 1) {
    let num2;
    const items = [];
    for (let num2 = 0; num2 < num; num2 = num2 + 1) {
      let sum = arg1 * num + num2;
      let tmp2 = num2;
      if (sum < arg0.length) {
        let arr1 = items.push(arg0[sum]);
      }
    }
    return items;
  } else {
    return arg0[arg1];
  }

};
      tmp1._getItemCount = function _getItemCount() {
  var arg0;

  if (arg0 <= null) {
    const _Object = Object;
    if (typeof Object(arg0).length === "number") {
      let length;
      let num = closure_0.props.numColumns;
      if (num > null) {
        num = 1;
      }
      if (num > 1) {
        const _Math = Math;
        length = Math.ceil(arg0.length / num);
      } else {
        length = arg0.length;
      }
      return length;
    }
  }
  return 0;

};
      tmp1._keyExtractor = function _keyExtractor() { /* body not rendered: F8215 */ };
      tmp1._renderer = function _renderer() { /* body not rendered: F8216 */ };
      tmp1._memoizedRenderer = closure_2.default(tmp1._renderer);
      _checkPropsResult = tmp1._checkProps(tmp1.props);
      props = tmp1.props;
      if (tmp1.props.viewabilityConfigCallbackPairs) {
        prop = props.viewabilityConfigCallbackPairs;
        tmp1._virtualizedListPairs = prop.map(() => {
  var arg0;

  const obj = { viewabilityConfig: arg0.viewabilityConfig, onViewableItemsChanged: closure_0._createOnViewableItemsChanged(arg0.onViewableItemsChanged) };
  return obj;

});
      } else if (props.onViewableItemsChanged) {
        prop1 = tmp1._virtualizedListPairs;
        obj1 = { viewabilityConfig: null, onViewableItemsChanged: null };
        obj1.viewabilityConfig = tmp1.props.viewabilityConfig;
        push = prop1.push;
        obj1.onViewableItemsChanged = tmp1._createOnViewableItemsChanged(() => { /* body not rendered: F8218 */ });
        arr1 = push(obj1);
      }
      return tmp1;
    }
    scrollToEnd(global) {
      if (this._listRef) {
        tmp2 = global;
        _listRef = tmp._listRef;
        scrollToEndResult = _listRef.scrollToEnd(global);
      }
      return;
    }
    scrollToIndex(global) {
      if (this._listRef) {
        tmp2 = global;
        _listRef = tmp._listRef;
        scrollToIndexResult = _listRef.scrollToIndex(global);
      }
      return;
    }
    scrollToItem(global) {
      if (this._listRef) {
        tmp2 = global;
        _listRef = tmp._listRef;
        scrollToItemResult = _listRef.scrollToItem(global);
      }
      return;
    }
    scrollToOffset(global) {
      if (this._listRef) {
        tmp2 = global;
        _listRef = tmp._listRef;
        scrollToOffsetResult = _listRef.scrollToOffset(global);
      }
      return;
    }
    recordInteraction() {
      if (this._listRef) {
        _listRef = this._listRef;
        recordInteractionResult = _listRef.recordInteraction();
      }
      return;
    }
    flashScrollIndicators() {
      if (this._listRef) {
        _listRef = this._listRef;
        result = _listRef.flashScrollIndicators();
      }
      return;
    }
    getScrollResponder() {
      if (this._listRef) {
        _listRef = this._listRef;
        return _listRef.getScrollResponder();
      } else {
        return;
      }
    }
    getNativeScrollRef() {
      if (this._listRef) {
        _listRef = this._listRef;
        return _listRef.getScrollRef();
      } else {
        return;
      }
    }
    getScrollableNode() {
      if (this._listRef) {
        _listRef = this._listRef;
        return _listRef.getScrollableNode();
      } else {
        return;
      }
    }
    setNativeProps(global) {
      self = this;
      if (self._listRef) {
        tmp = global;
        _listRef = self._listRef;
        setNativePropsResult = _listRef.setNativeProps(global);
      }
      return;
    }
    componentDidUpdate(global) {
      tmp = closure_1_7(global.numColumns === this.props.numColumns, "Changing numColumns on the fly is not supported. Change the key prop on FlatList when changing the number of columns to force a fresh render of the component.");
      tmp2 = closure_1_7(global.onViewableItemsChanged == null === (this.props.onViewableItemsChanged == null), "Changing onViewableItemsChanged nullability on the fly is not supported");
      tmp3 = closure_1_7(!closure_1_6(global.viewabilityConfig, this.props.viewabilityConfig), "Changing viewabilityConfig on the fly is not supported");
      tmp4 = closure_1_7(global.viewabilityConfigCallbackPairs === this.props.viewabilityConfigCallbackPairs, "Changing viewabilityConfigCallbackPairs on the fly is not supported");
      _checkPropsResult = this._checkProps(this.props);
      return;
    }
    _checkProps(global) {
      ({ getItem, onViewableItemsChanged } = global);
      num = this.props.numColumns;
      ({ getItemCount, horizontal, columnWrapperStyle, viewabilityConfigCallbackPairs } = global);
      if (num > null) {
        num = 1;
      }
      tmp = closure_1_7;
      tmp2 = !getItem && !getItemCount;
      tmpResult = tmp(tmp2, "FlatList does not support custom data formats.");
      if (num > 1) {
        str2 = "numColumns does not support horizontal.";
        tmpResult1 = tmp(!horizontal, "numColumns does not support horizontal.");
      } else {
        str = "columnWrapperStyle not supported for single column lists";
        tmpResult2 = tmp(!columnWrapperStyle, "columnWrapperStyle not supported for single column lists");
      }
      if (onViewableItemsChanged) {
        onViewableItemsChanged = viewabilityConfigCallbackPairs;
      }
      tmpResult3 = tmp(!onViewableItemsChanged, "FlatList does not support setting both onViewableItemsChanged and viewabilityConfigCallbackPairs.");
      return;
    }
    _pushMultiColumnViewable(global, require) {
      closure_0 = global;
      closure_1 = require;
      num = this.props.numColumns;
      if (num > null) {
        num = 1;
      }
      closure_2 = num;
      keyExtractor = this.props.keyExtractor;
      if (keyExtractor > null) {
        keyExtractor = closure_9;
      }
      closure_3 = keyExtractor;
      item = require.item;
      item1 = item.forEach(function() { /* body not rendered: F8219 */ });
      return;
    }
    _createOnViewableItemsChanged(global) {
      closure_1 = this;
      closure_0 = global;
      return () => {
  var arg0;

  let num = closure_1.props.numColumns;
  if (num > null) {
    num = 1;
  }
  const tmp = closure_0;
  if (tmp) {
    if (num > 1) {
      const items = [];
      closure_0 = items;
      const items1 = [];
      closure_1 = items1;
      const viewableItems = arg0.viewableItems;
      const item = viewableItems.forEach(() => { /* body not rendered: F10358 */ });
      const changed = arg0.changed;
      const item1 = changed.forEach(() => { /* body not rendered: F10359 */ });
      const obj = { viewableItems: null, changed: null };
      obj.viewableItems = items1;
      obj.changed = items;
      tmp(obj);
    } else {
      tmp(arg0);
    }
  }

};
    }
    render() {
      self = this;
      props = this.props;
      ({ numColumns, columnWrapperStyle, removeClippedSubviews, strictMode } = props);
      if (strictMode >= undefined) {
        strictMode = false;
      }
      arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ numColumns: 0, columnWrapperStyle: 0, removeClippedSubviews: 0, strictMode: 0 }));
      obj = {};
      tmp3 = strictMode ? self._memoizedRenderer : self._renderer;
      jsx = closure_1_4.jsx;
      tmp4 = closure_1_8;
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
      ({ _getItem: obj.getItem, _getItemCount: obj.getItemCount, _keyExtractor: obj.keyExtractor, _captureRef: obj.ref, _virtualizedListPairs: obj.viewabilityConfigCallbackPairs } = self);
      if (closure_1_0.shouldUseRemoveClippedSubviewsAsDefaultOnIOS()) {
        if (removeClippedSubviews > null) {
          removeClippedSubviews = true;
        }
        flag = removeClippedSubviews;
      } else {
        flag = removeClippedSubviews;
        if (removeClippedSubviews > null) {
          flag = true;
        }
      }
      obj.removeClippedSubviews = flag;
      arraySpreadResult2 = HermesBuiltin.arraySpread(obj, tmp3(self.props.ListItemComponent, self.props.renderItem, columnWrapperStyle, numColumns, self.props.extraData));
      return jsx(tmp4, obj);
    }
  }
  const prototype = FlatList.prototype;
  closure_12 = FlatList;
  closure_10 = _default.create({ row: { flexDirection: "row" } });
  closure_11 = FlatList;
}
