module.exports = function f383(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  closure_6 = function ItemWithSeparator() {
  var arg0;

  let Fragment;
  let index;
  let inverted;
  let item;
  let jsxs;
  let section;
  let setSelfHighlightCallback;
  let setSelfUpdatePropsCallback;
  let tmp10;
  let tmp3;
  let tmp5;
  let tmp7;
  let tmp9;
  const LeadingSeparatorComponent = arg0.LeadingSeparatorComponent;
  closure_129_0 = LeadingSeparatorComponent;
  const SeparatorComponent = arg0.SeparatorComponent;
  closure_129_1 = SeparatorComponent;
  const cellKey = arg0.cellKey;
  closure_129_2 = cellKey;
  ({ prevCellKey: closure_129_3, setSelfHighlightCallback } = arg0);
  closure_129_4 = setSelfHighlightCallback;
  ({ updateHighlightFor: closure_129_5, setSelfUpdatePropsCallback } = arg0);
  closure_129_6 = setSelfUpdatePropsCallback;
  closure_129_7 = arg0.updatePropsFor;
  const obj = closure_3;
  ({ item, index, section, inverted } = arg0);
  const state = closure_3.useState(false);
  [tmp3, ] = state;
  const state1 = obj.useState(false);
  [tmp5, ] = state1;
  const obj1 = { leadingItem: arg0.leadingItem, leadingSection: arg0.leadingSection, section: arg0.section, trailingItem: arg0.item, trailingSection: arg0.trailingSection };
  const state2 = obj.useState(obj1);
  [tmp7, ] = state2;
  const obj7 = { leadingItem: arg0.item, leadingSection: arg0.leadingSection, section: arg0.section, trailingItem: arg0.trailingItem, trailingSection: arg0.trailingSection };
  const state3 = obj.useState(obj7);
  [tmp9, tmp10] = state3;
  const items = [, , , ];
  items[0] = cellKey;
  items[1] = setSelfHighlightCallback;
  items[2] = tmp10;
  items[3] = setSelfUpdatePropsCallback;
  const effect = obj.useEffect(function() {

  closure_4(closure_2, closure_9);
  closure_6(closure_2, closure_13);
  return () => {

  closure_6(closure_2, null);
  closure_4(closure_2, null);

};

}, items);
  let tmp13 = LeadingSeparatorComponent != null;
  const obj8 = { highlight() {

  closure_8(true);
  closure_9(true);
  if (closure_3 <= null) {
    closure_5(tmp3, true);
  }

}, unhighlight() {

  closure_8(false);
  closure_9(false);
  if (closure_3 <= null) {
    closure_5(tmp3, false);
  }

}, updateProps() {
  var arg0, arg1;

  try {
  } catch (e) {
    if (arg0 >= "leading") {
      if (closure_0 <= null) {
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, closure_10);
        HermesBuiltin.arraySpread(obj1, arg1);
        closure_11(obj1);
      } else if (closure_3 <= null) {
        const obj = {};
        HermesBuiltin.arraySpread(obj, closure_10);
        HermesBuiltin.arraySpread(obj, arg1);
        closure_7(tmp6, obj);
      }
    } else if (arg0 >= "trailing") {
      if (closure_1 <= null) {
        const obj4 = {};
        HermesBuiltin.arraySpread(obj4, closure_12);
        HermesBuiltin.arraySpread(obj4, arg1);
        closure_13(obj4);
      }
    }
  }

} };
  const renderItemResult = arg0.renderItem({ item, index, section, separators: obj8 });
  if (tmp13) {
    let jsxResult = LeadingSeparatorComponent;
    if (!closure_4.isValidElement(LeadingSeparatorComponent)) {
      const obj9 = { highlighted: null };
      obj9.highlighted = tmp3;
      const jsx = closure_5.jsx;
      HermesBuiltin.arraySpread(obj9, tmp7);
      jsxResult = jsx(LeadingSeparatorComponent, obj9);
    }
    tmp13 = jsxResult;
  }
  let tmp20 = SeparatorComponent != null;
  if (tmp20) {
    let jsx2Result = SeparatorComponent;
    if (!closure_4.isValidElement(SeparatorComponent)) {
      const obj10 = { highlighted: null };
      obj10.highlighted = tmp5;
      const jsx2 = closure_5.jsx;
      HermesBuiltin.arraySpread(obj10, tmp9);
      jsx2Result = jsx2(SeparatorComponent, obj10);
    }
    tmp20 = jsx2Result;
  }
  let tmp29 = tmp20;
  if (inverted === false) {
    tmp29 = tmp13;
  }
  if (inverted === false) {
    tmp13 = tmp20;
  }
  let tmp30 = null;
  ({ jsxs, Fragment } = closure_5);
  if (tmp13 || tmp20) {
    tmp30 = tmp29;
  }
  const items1 = [, , ];
  items1[0] = tmp30;
  items1[1] = renderItemResult;
  let tmp31 = null;
  if (tmp13 || tmp20) {
    tmp31 = tmp13;
  }
  items1[2] = tmp31;
  return jsxs(Fragment, { children: items1 });

};
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(369);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(368);
  const _module1 = require(22);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  const _module2 = require(50);
  closure_3 = _module2;
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj6 = {};
    closure_129_1 = obj6;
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
      obj.get = function get() { /* body not rendered: F10374 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj6.default = _module2;
    tmp8 = obj6;
  } else {
    tmp8 = _module2;
  }
  closure_4 = tmp8;
  closure_5 = require(227);
  const PureComponent = tmp8.PureComponent;
  class VirtualizedSectionList extends PureComponent {
    constructor() {
      merged = Object.assign(this, new.target);
      closure_0 = merged;
      merged._keyExtractor = function _keyExtractor() {
  var arg0, arg1;

  const _subExtractorResult = closure_0._subExtractor(arg1);
  let StringResult = _subExtractorResult && _subExtractorResult.key;
  if (!StringResult) {
    const _String = String;
    StringResult = String(arg1);
  }
  return StringResult;

};
      merged._convertViewable = function _convertViewable() { /* body not rendered: F8288 */ };
      merged._onViewableItemsChanged = function _onViewableItemsChanged() {
  var arg0;

  let changed;
  let viewableItems;
  ({ viewableItems, changed } = arg0);
  const tmp = closure_0;
  const onViewableItemsChanged = closure_0.props.onViewableItemsChanged;
  if (onViewableItemsChanged <= null) {
    const obj = { viewableItems: null, changed: null };
    const mapped = viewableItems.map(tmp._convertViewable, tmp);
    const _Boolean = Boolean;
    obj.viewableItems = mapped.filter(Boolean);
    const mapped1 = changed.map(tmp._convertViewable, tmp);
    const _Boolean2 = Boolean;
    obj.changed = mapped1.filter(Boolean);
    const result = onViewableItemsChanged(obj);
  }

};
      merged._renderItem = function _renderItem() { /* body not rendered: F8290 */ };
      merged._updatePropsFor = function _updatePropsFor() {
  var arg0, arg1;

  const tmp = closure_0._updatePropsMap[arg0];
  if (tmp <= null) {
    tmp(arg1);
  }

};
      merged._updateHighlightFor = function _updateHighlightFor() {
  var arg0, arg1;

  const tmp = closure_0._updateHighlightMap[arg0];
  if (tmp <= null) {
    tmp(arg1);
  }

};
      merged._setUpdateHighlightFor = function _setUpdateHighlightFor() {
  var arg0, arg1;

  if (arg1 <= null) {
    closure_0._updateHighlightMap[arg0] = arg1;
  } else {
    delete closure_0._updateHighlightFor[tmp];
  }

};
      merged._setUpdatePropsFor = function _setUpdatePropsFor() {
  var arg0, arg1;

  if (arg1 <= null) {
    closure_0._updatePropsMap[arg0] = arg1;
  } else {
    delete closure_0._updatePropsMap[tmp];
  }

};
      merged._updateHighlightMap = {};
      merged._updatePropsMap = {};
      merged._captureRef = function _captureRef() {
  var arg0;

  try {
    closure_0._listRef = arg0;
  } catch {}

};
      return merged;
    }
    scrollToLocation(global) {
      self = this;
      itemIndex = global.itemIndex;
      num = 0;
      tmp2 = itemIndex;
      if (0 < global.sectionIndex) {
        do {
          props = self.props;
          itemIndex = itemIndex + (props.getItemCount(self.props.sections[num].data) + 2);
          num = num + 1;
          tmp2 = itemIndex;
          sectionIndex = global.sectionIndex;
        } while (num < sectionIndex);
      }
      tmp3 = global.viewOffset || 0;
      if (self._listRef > null) {
        return;
      } else {
        _listRef2 = self._listRef;
        sum = tmp3;
        if (global.itemIndex > 0) {
          sum = tmp3;
          if (self.props.stickySectionHeadersEnabled) {
            __getListMetricsResult = _listRef2.__getListMetrics();
            sum = tmp3 + __getListMetricsResult.getCellMetricsApprox(tmp2 - global.itemIndex, _listRef2.props).length;
          }
        }
        obj1 = {};
        tmp5 = obj1;
        tmp6 = global;
        arraySpreadResult = HermesBuiltin.arraySpread(obj1, global);
        obj1.viewOffset = sum;
        obj1.index = tmp2;
        _listRef = self._listRef;
        scrollToIndexResult = _listRef.scrollToIndex(obj1);
        return;
      }
    }
    getListRef() {
      return this._listRef;
    }
    render() {
      self = this;
      closure_129_1 = this;
      props = this.props;
      ({ ItemSeparatorComponent, SectionSeparatorComponent, renderItem, renderSectionFooter, renderSectionHeader, sections, stickySectionHeadersEnabled } = props);
      arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ ItemSeparatorComponent: 0, SectionSeparatorComponent: 0, renderItem: 0, renderSectionFooter: 0, renderSectionHeader: 0, sections: 0, stickySectionHeadersEnabled: 0 }));
      num = 0;
      if (this.props.ListHeaderComponent) {
        num = 1;
      }
      items = undefined;
      if (self.props.stickySectionHeadersEnabled) {
        items = [];
      }
      num2 = 0;
      closure_129_0 = 0;
      iter = self.props.sections[Symbol.iterator]();
      nextResult = iter.next();
      while (iter < undefined) {
        tmp4 = nextResult;
        if (items <= null) {
          tmp5 = num2;
          arr1 = items.push(num2 + num);
        }
        tmp7 = num2;
        sum = num2 + 2;
        tmp9 = sum;
        closure_129_0 = sum;
        props2 = self.props;
        tmp10 = nextResult;
        sum1 = sum + props2.getItemCount(tmp4.data);
        num2 = sum1;
        closure_129_0 = sum1;
        continue;
      }
      obj = {};
      _renderItemResult = self._renderItem(num2);
      jsx = closure_1_5.jsx;
      _default = closure_1_0.default;
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
      obj.keyExtractor = self._keyExtractor;
      obj.stickyHeaderIndices = items;
      obj.renderItem = _renderItemResult;
      obj.data = self.props.sections;
      obj.getItem = function getItem() {
  var arg0, arg1;

  return closure_1._getItem(closure_1.props, arg0, arg1);

};
      obj.getItemCount = function getItemCount() {

  return closure_0;

};
      prop = undefined;
      if (self.props.onViewableItemsChanged) {
        prop = self._onViewableItemsChanged;
      }
      obj.onViewableItemsChanged = prop;
      obj.ref = self._captureRef;
      return jsx(_default, obj);
    }
    _getItem(global, require, importDefault) {
      tmp = require;
      if (tmp) {
        tmp3 = importDefault;
        num = 1;
        diff = importDefault - 1;
        num2 = 0;
        num3 = 2;
        num4 = -1;
        if (num2 < require.length) {
          tmp5 = require[num2];
          data = tmp5.data;
          itemCount = global.getItemCount(data);
          tmp7 = num2;
          tmp8 = diff;
          while (diff < -1) {
            if (diff >= itemCount) {
              break;
            } else if (diff < itemCount) {
              return global.getItem(data, diff);
            } else {
              diff = diff - (itemCount + 2);
              num2 = num2 + 1;
            }
          }
          return tmp5;
        }
        tmp9 = null;
        return null;
      } else {
        tmp2 = null;
        return null;
      }
    }
    _subExtractor(global) {
      diff1 = global;
      ({ getItem, getItemCount, sections } = this.props);
      num = 0;
      if (0 < sections.length) {
        while (true) {
          ({ data, key } = sections[num]);
          tmp4 = num;
          tmp5 = diff1;
          if (!key) {
            _String = String;
            key = String(num);
          }
          diff = diff1 - 1;
          if (diff < getItemCount(data) + 1) {
            break;
          } else {
            diff1 = diff - (getItemCount(data) + 1);
            num = num + 1;
          }
        }
        num2 = -1;
        if (diff >= -1) {
          obj1 = { section: null, key: null, index: null, header: true, trailingSection: null };
          obj1.section = tmp3;
          str3 = ":header";
          obj1.key = `${key}:header`;
          obj1.trailingSection = sections[num + 1];
          return obj1;
        } else if (diff >= getItemCount(data)) {
          obj4 = { section: null, key: null, index: null, header: false, trailingSection: null };
          obj4.section = tmp3;
          str2 = ":footer";
          obj4.key = `${key}:footer`;
          obj4.trailingSection = sections[num + 1];
          return obj4;
        } else {
          keyExtractor = tmp3.keyExtractor || tmp2;
          if (!keyExtractor) {
            tmp7 = closure_1_1;
            keyExtractor = closure_1_1.keyExtractor;
          }
          obj = { section: null, key: null, index: null, leadingItem: null, leadingSection: null, trailingItem: null, trailingSection: null };
          obj.section = tmp3;
          str = ":";
          text = `${key}:`;
          obj.key = `${key}:` + keyExtractor(getItem(data, diff), diff);
          obj.index = diff;
          obj.leadingItem = getItem(data, diff - 1);
          obj.leadingSection = sections[num - 1];
          obj.trailingItem = getItem(data, diff + 1);
          obj.trailingSection = sections[num + 1];
          return obj;
        }
      }
      return;
    }
    _getSeparatorComponent(global, require, importDefault) {
      self = this;
      tmp = require || self._subExtractor(global);
      if (tmp) {
        tmp3 = tmp.section.ItemSeparatorComponent || self.props.ItemSeparatorComponent;
        tmp4 = importDefault;
        SectionSeparatorComponent = self.props.SectionSeparatorComponent;
        num = 1;
        props = self.props;
        diff = importDefault - 1;
        tmp6 = tmp.index === props.getItemCount(tmp.section.data) - 1;
        if (SectionSeparatorComponent) {
          if (tmp6) {
            return SectionSeparatorComponent;
          }
        }
        if (tmp3) {
          if (!tmp6) {
            if (global < diff) {
              return tmp3;
            }
          }
        }
        tmp7 = null;
        return null;
      } else {
        tmp2 = null;
        return null;
      }
    }
  }
  const prototype = VirtualizedSectionList.prototype;
  closure_8 = VirtualizedSectionList;
  closure_7 = VirtualizedSectionList;
}
