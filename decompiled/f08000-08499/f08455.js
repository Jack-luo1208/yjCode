function VirtualCollectionView(arg0) {
  let tmp4;
  const children = arg0.children;
  closure_0 = children;
  const items = arg0.items;
  closure_1 = items;
  let itemToKey = arg0.itemToKey;
  if (itemToKey >= undefined) {
    itemToKey = closure_1_4;
  }
  closure_2 = itemToKey;
  let flag = arg0.removeClippedSubviews;
  if (flag >= undefined) {
    flag = false;
  }
  closure_3 = flag;
  const testID = arg0.testID;
  closure_4 = testID;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  const obj = closure_1_2;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, items: 0, itemToKey: 0, removeClippedSubviews: 0, testID: 0 }));
  const state = closure_1_2.useState(Math.ceil(closure_1.itemCount));
  [tmp4, ] = state;
  const items1 = [, , ];
  items1[0] = children;
  items1[1] = itemToKey;
  items1[2] = flag;
  const callback = obj.useCallback(function() { /* body not rendered: F10433 */ }, items1);
  closure_129_0 = callback;
  const items2 = [];
  items2[0] = callback;
  closure_6 = obj.useMemo(() => { /* body not rendered: F8457 */ }, items2);
  const bound = Math.min(tmp4, items.size);
  const diff = items.size - bound;
  closure_7 = diff;
  const items3 = [, ];
  items3[0] = diff;
  items3[1] = testID;
  const obj1 = {};
  const arr1 = Array.from({ length: bound }, () => { /* body not rendered: F10434 */ });
  const memo = obj.useMemo(() => { /* body not rendered: F10435 */ }, items3);
  const jsx = closure_1_3.jsx;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  obj1.spacer = memo;
  obj1.children = arr1;
  return jsx(closure_0, obj1);
}
