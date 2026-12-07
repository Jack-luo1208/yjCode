function render() {
  let ItemSeparatorComponent;
  let SectionSeparatorComponent;
  let renderItem;
  let renderSectionFooter;
  let renderSectionHeader;
  let sections;
  let stickySectionHeadersEnabled;
  const self = this;
  closure_129_1 = this;
  const props = this.props;
  ({ ItemSeparatorComponent, SectionSeparatorComponent, renderItem, renderSectionFooter, renderSectionHeader, sections, stickySectionHeadersEnabled } = props);
  let num = 0;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ ItemSeparatorComponent: 0, SectionSeparatorComponent: 0, renderItem: 0, renderSectionFooter: 0, renderSectionHeader: 0, sections: 0, stickySectionHeadersEnabled: 0 }));
  if (this.props.ListHeaderComponent) {
    num = 1;
  }
  let items;
  if (self.props.stickySectionHeadersEnabled) {
    items = [];
  }
  let num2 = 0;
  closure_129_0 = 0;
  const iter = self.props.sections[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp4 = nextResult;
    if (items <= null) {
      let tmp5 = num2;
      let arr1 = items.push(num2 + num);
    }
    let tmp7 = num2;
    let sum = num2 + 2;
    let tmp9 = sum;
    closure_129_0 = sum;
    let props2 = self.props;
    let tmp10 = nextResult;
    let sum1 = sum + props2.getItemCount(tmp4.data);
    num2 = sum1;
    closure_129_0 = sum1;
    continue;
  }
  const obj = {};
  const jsx = closure_1_5.jsx;
  const _default = closure_1_0.default;
  const _renderItemResult = self._renderItem(num2);
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.keyExtractor = self._keyExtractor;
  obj.stickyHeaderIndices = items;
  obj.renderItem = _renderItemResult;
  obj.data = self.props.sections;
  obj.getItem = function getItem() { /* body not rendered: F8296 */ };
  obj.getItemCount = function getItemCount() { /* body not rendered: F8297 */ };
  let prop;
  if (self.props.onViewableItemsChanged) {
    prop = self._onViewableItemsChanged;
  }
  obj.onViewableItemsChanged = prop;
  obj.ref = self._captureRef;
  return jsx(_default, obj);
}
