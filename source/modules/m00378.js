module.exports = function f380(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(379);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const _module1 = require(50);
  closure_2 = _module1;
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj4 = {};
    closure_129_1 = obj4;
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
      obj.get = function get() { /* body not rendered: F10373 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(300);
  closure_3 = _module2;
  closure_4 = require(227);
  const PureComponent = tmp6.PureComponent;
  class CellRenderer extends PureComponent {
    constructor() {
      merged = Object.assign(this, new.target);
      closure_129_0 = merged;
      obj = { separatorProps: { highlighted: false, leadingItem: merged.props.item } };
      merged.state = obj;
      merged._separators = { highlight() {

  let props;
  let props2;
  ({ props, props: props2 } = closure_0);
  const items = [, ];
  ({ cellKey: arr[0], prevCellKey: arr[1] } = props);
  props2.onUpdateSeparators(items, { highlighted: true });

}, unhighlight() {

  let props;
  let props2;
  ({ props, props: props2 } = closure_0);
  const items = [, ];
  ({ cellKey: arr[0], prevCellKey: arr[1] } = props);
  props2.onUpdateSeparators(items, { highlighted: false });

}, updateProps() {
  var arg0, arg1;

  const props = closure_0.props;
  let prevCellKey = props.cellKey;
  const props2 = closure_0.props;
  const onUpdateSeparators = props2.onUpdateSeparators;
  if (arg0 >= "leading") {
    prevCellKey = props.prevCellKey;
  }
  const items = [];
  items[0] = prevCellKey;
  onUpdateSeparators(items, arg1);

} };
      merged._onLayout = function _onLayout() {
  var arg0;

  const tmp = closure_0;
  const props = closure_0.props;
  const onCellLayout = props.onCellLayout;
  if (onCellLayout <= null) {
    onCellLayout(arg0, tmp.props.cellKey, tmp.props.index);
  }

};
      merged._onCellFocusCapture = function _onCellFocusCapture() {
  var arg0;

  const props = closure_0.props;
  const onCellFocusCapture = props.onCellFocusCapture;
  if (onCellFocusCapture <= null) {
    onCellFocusCapture(closure_0.props.cellKey);
  }

};
      return merged;
    }
    static getDerivedStateFromProps(global, require) {
      if (global.item < require.separatorProps.leadingItem) {
        obj = { separatorProps: null };
        obj1 = {};
        tmp3 = obj1;
        arraySpreadResult = HermesBuiltin.arraySpread(obj1, require.separatorProps);
        obj1.leadingItem = global.item;
        obj.separatorProps = obj1;
        return obj;
      } else {
        tmp2 = null;
        return null;
      }
    }
    updateSeparatorProps(global) {
      closure_0 = global;
      setStateResult = this.setState(function() {
  var arg0;

  const obj = { separatorProps: null };
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, arg0.separatorProps);
  HermesBuiltin.arraySpread(obj1, closure_0);
  obj.separatorProps = obj1;
  return obj;

});
      return;
    }
    componentWillUnmount() {
      props = this.props;
      onUnmountResult = props.onUnmount(this.props.cellKey);
      return;
    }
    _renderElement(global, require, importDefault, importAll) {
      if (global) {
        if (require) {
          tmp = globalThis;
          _console = console;
          str = "VirtualizedList: Both ListItemComponent and renderItem props are present. ListItemComponent will take precedence over renderItem.";
          warnResult = console.warn("VirtualizedList: Both ListItemComponent and renderItem props are present. ListItemComponent will take precedence over renderItem.");
        }
      }
      self = this;
      if (require) {
        tmp5 = closure_1_4;
        obj1 = { item: null, index: null, separators: null };
        obj1.item = importDefault;
        obj1.index = importAll;
        obj1.separators = self._separators;
        return closure_1_4.jsx(require, obj1);
      } else if (global) {
        obj = { item: null, index: null, separators: null };
        obj.item = importDefault;
        obj.index = importAll;
        obj.separators = self._separators;
        return global(obj);
      } else {
        tmp3 = closure_1_1;
        str2 = "VirtualizedList: Either ListItemComponent or renderItem props are required but none were found.";
        flag = false;
        defaultResult = closure_1_1.default(false, "VirtualizedList: Either ListItemComponent or renderItem props are required but none were found.");
        return;
      }
    }
    render() {
      self = this;
      props = this.props;
      ({ CellRendererComponent, ItemSeparatorComponent, horizontal, item, index, inversionStyle, onCellLayout } = props);
      cellKey = props.cellKey;
      _renderElementResult = this._renderElement(props.renderItem, props.ListItemComponent, item, index);
      tmp2 = ItemSeparatorComponent;
      if (!closure_1_2.isValidElement(ItemSeparatorComponent)) {
        jsxResult = ItemSeparatorComponent;
        if (jsxResult) {
          tmp4 = closure_1_4;
          obj = {};
          tmp5 = obj;
          jsx = closure_1_4.jsx;
          arraySpreadResult = HermesBuiltin.arraySpread(obj, self.state.separatorProps);
          jsxResult = jsx(ItemSeparatorComponent, obj);
        }
        tmp2 = jsxResult;
      }
      if (inversionStyle) {
        tmp9 = closure_1_6;
        if (horizontal) {
          items = [, ];
          items[0] = tmp9.rowReverse;
          items[1] = inversionStyle;
          items1 = items;
        } else {
          items1 = [, ];
          items1[0] = tmp9.columnReverse;
          items1[1] = inversionStyle;
        }
        tmp7 = items1;
      } else {
        tmp7 = inversionStyle;
        if (horizontal) {
          tmp8 = closure_1_6;
          items2 = [, ];
          items2[0] = closure_1_6.row;
          items2[1] = inversionStyle;
          tmp7 = items2;
        }
      }
      tmp10 = closure_1_4;
      jsxs = closure_1_4.jsxs;
      if (CellRendererComponent) {
        obj1 = { cellKey: null, index: null, item: null, style: null, onFocusCapture: null };
        obj1.cellKey = cellKey;
        obj1.index = index;
        obj1.item = item;
        obj1.style = tmp7;
        obj1.onFocusCapture = self._onCellFocusCapture;
        if (onCellLayout) {
          obj8 = { onLayout: null };
          obj8.onLayout = self._onLayout;
          onCellLayout = obj8;
        }
        tmp17 = obj1;
        tmp18 = onCellLayout;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, onCellLayout);
        items3 = [, ];
        items3[0] = _renderElementResult;
        items3[1] = tmp2;
        obj1.children = items3;
        jsxsResult = jsxs(CellRendererComponent, obj1);
        obj4 = tmp10;
      } else {
        tmp11 = closure_1_3;
        obj9 = { style: null, onFocusCapture: null };
        obj9.style = tmp7;
        obj9.onFocusCapture = self._onCellFocusCapture;
        tmp12 = onCellLayout;
        View = closure_1_3.View;
        if (onCellLayout) {
          obj10 = { onLayout: null };
          obj10.onLayout = self._onLayout;
          tmp12 = obj10;
        }
        tmp13 = obj9;
        tmp14 = tmp12;
        arraySpreadResult2 = HermesBuiltin.arraySpread(obj9, tmp12);
        items4 = [, ];
        items4[0] = _renderElementResult;
        items4[1] = tmp2;
        obj9.children = items4;
        jsxsResult = jsxs(View, obj9);
        obj4 = tmp10;
      }
      obj11 = { cellKey: self.props.cellKey, children: jsxsResult };
      return obj4.jsx(closure_1_0.VirtualizedListCellContextProvider, obj11);
    }
  }
  const prototype = CellRenderer.prototype;
  closure_7 = CellRenderer;
  closure_5 = CellRenderer;
  const StyleSheet = _module2.StyleSheet;
  closure_6 = StyleSheet.create({ row: { flexDirection: "row" }, rowReverse: { flexDirection: "row-reverse" }, columnReverse: { flexDirection: "column-reverse" } });
}
