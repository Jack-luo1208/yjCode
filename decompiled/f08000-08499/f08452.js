function VirtualView(arg0) {
  let nativeID;
  let ref;
  let removeClippedSubviews;
  let style;
  let tmp2;
  let hiddenStyle = arg0.hiddenStyle;
  const children = arg0.children;
  if (hiddenStyle >= undefined) {
    hiddenStyle = closure_2_9;
  }
  closure_129_0 = hiddenStyle;
  ({ nativeID, style, onModeChange: closure_129_1 } = arg0);
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  ({ ref, removeClippedSubviews } = arg0);
  const state = closure_2_3.useState(closure_1_0);
  [tmp2, ] = state;
  const tmp3 = tmp2 !== closure_2_8;
  closure_129_3 = tmp3;
  closure_129_4 = closure_2_1.useVirtualViewLogging(tmp3, nativeID);
  const obj = { initialHidden: closure_1_1, nativeID, ref, removeClippedSubviews, renderState: null, style: null, onModeChange: null, children: null };
  const tmp5 = closure_2_6;
  obj.renderState = tmp3 ? tmp5.None : tmp5.Rendered;
  let composeResult = style;
  const jsx = closure_2_4.jsx;
  const tmp4 = closure_2_7;
  if (tmp3) {
    const _default = closure_2_0.default;
    composeResult = _default.compose(style, closure_2_2.default(tmp2));
  }
  obj.style = composeResult;
  obj.onModeChange = function handleModeChange() { /* body not rendered: F10432 */ };
  let tmp9 = null;
  if (!tmp3) {
    tmp9 = children;
  }
  obj.children = tmp9;
  return jsx(tmp4, obj);
}
