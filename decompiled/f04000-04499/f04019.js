function ItemWithSeparator(arg0) {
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
  const obj = closure_1_3;
  ({ item, index, section, inverted } = arg0);
  const state = closure_1_3.useState(false);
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
  const effect = obj.useEffect(function() { /* body not rendered: F8283 */ }, items);
  let tmp13 = LeadingSeparatorComponent != null;
  const obj8 = { highlight() { /* body not rendered: F8284 */ }, unhighlight() { /* body not rendered: F8285 */ }, updateProps() { /* body not rendered: F8286 */ } };
  const renderItemResult = arg0.renderItem({ item, index, section, separators: obj8 });
  if (tmp13) {
    let jsxResult = LeadingSeparatorComponent;
    if (!closure_1_4.isValidElement(LeadingSeparatorComponent)) {
      const obj9 = { highlighted: null };
      obj9.highlighted = tmp3;
      const jsx = closure_1_5.jsx;
      HermesBuiltin.arraySpread(obj9, tmp7);
      jsxResult = jsx(LeadingSeparatorComponent, obj9);
    }
    tmp13 = jsxResult;
  }
  let tmp20 = SeparatorComponent != null;
  if (tmp20) {
    let jsx2Result = SeparatorComponent;
    if (!closure_1_4.isValidElement(SeparatorComponent)) {
      const obj10 = { highlighted: null };
      obj10.highlighted = tmp5;
      const jsx2 = closure_1_5.jsx;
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
  ({ jsxs, Fragment } = closure_1_5);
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
}
