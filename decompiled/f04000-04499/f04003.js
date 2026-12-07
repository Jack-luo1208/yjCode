function CellRenderer() {
  const merged = Object.assign(this, new.target);
  closure_129_0 = merged;
  const obj = { separatorProps: { highlighted: false, leadingItem: merged.props.item } };
  merged.state = obj;
  merged._separators = { highlight() { /* body not rendered: F8274 */ }, unhighlight() { /* body not rendered: F8275 */ }, updateProps() { /* body not rendered: F8276 */ } };
  merged._onLayout = function _onLayout() { /* body not rendered: F8277 */ };
  merged._onCellFocusCapture = function _onCellFocusCapture() { /* body not rendered: F8278 */ };
  return merged;
}
