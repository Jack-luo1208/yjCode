function _updateCellsToRender() {
  let _updateViewableItems;
  let obj;
  let props;
  try {
    obj = closure_1_0;
    ({ _updateViewableItems, props } = closure_1_0);
  } catch (e) {
    _updateViewableItems(props, obj.state.cellsAroundViewport);
    obj.setState(function() { /* body not rendered: F10368 */ });
  }
}
