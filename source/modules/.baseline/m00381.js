module.exports = function f383(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  closure_6 = function ItemWithSeparator() { /* body not rendered: F4019 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F4020 */ } };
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
      const item = keys.forEach(() => { /* body not rendered: F8282 */ });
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
      merged._keyExtractor = function _keyExtractor() { /* body not rendered: F8287 */ };
      merged._convertViewable = function _convertViewable() { /* body not rendered: F8288 */ };
      merged._onViewableItemsChanged = function _onViewableItemsChanged() { /* body not rendered: F8289 */ };
      merged._renderItem = function _renderItem() { /* body not rendered: F8290 */ };
      merged._updatePropsFor = function _updatePropsFor() { /* body not rendered: F8291 */ };
      merged._updateHighlightFor = function _updateHighlightFor() { /* body not rendered: F8292 */ };
      merged._setUpdateHighlightFor = function _setUpdateHighlightFor() { /* body not rendered: F8293 */ };
      merged._setUpdatePropsFor = function _setUpdatePropsFor() { /* body not rendered: F8294 */ };
      merged._updateHighlightMap = {};
      merged._updatePropsMap = {};
      merged._captureRef = function _captureRef() { /* body not rendered: F8295 */ };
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
      obj.getItem = function getItem() { /* body not rendered: F8296 */ };
      obj.getItemCount = function getItemCount() { /* body not rendered: F8297 */ };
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
