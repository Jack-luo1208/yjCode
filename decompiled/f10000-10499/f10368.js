function f10368(arg0, arg1) {
  const result = closure_1_0._adjustCellsAroundViewport(arg1, arg0.cellsAroundViewport, arg0.pendingScrollUpdateCount);
  const _createRenderMaskResult = closure_2_23._createRenderMask(arg1, result, closure_1_0._getNonViewportRenderRegions(arg1));
  if (result.first >= arg0.cellsAroundViewport.first) {
    if (result.last >= arg0.cellsAroundViewport.last) {
      if (_createRenderMaskResult.equals(arg0.renderMask)) {
        return null;
      }
    }
  }
  return { cellsAroundViewport: result, renderMask: _createRenderMaskResult };
}
