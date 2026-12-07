function _createRenderMask(arg0, arg1, arg2) {
  const itemCount = arg0.getItemCount(arg0.data);
  let tmp2 = arg1.first >= 0;
  const _default = closure_1_11.default;
  if (tmp2) {
    tmp2 = arg1.last >= arg1.first - 1;
  }
  if (tmp2) {
    tmp2 = arg1.last < itemCount;
  }
  _default(tmp2, "Invalid cells around viewport \"[" + arg1.first + ", " + arg1.last + "]\" was passed to VirtualizedList._createRenderMask");
  const cellRenderMask = new closure_1_2.CellRenderMask(itemCount);
  if (itemCount > 0) {
    let items1 = arg2;
    const items = [];
    items[0] = arg1;
    if (arg2 > null) {
      items1 = [];
    }
    HermesBuiltin.applyArguments(items1, 1);
    const tmp9 = items[Symbol.iterator]();
    while (tmp9 < undefined) {
      let addCellsResult = cellRenderMask.addCells(tmp11);
      continue;
    }
    if (arg0.initialScrollIndex > null) {
      cellRenderMask.addCells(closure_1_23._initialRenderRegion(arg0));
    }
    const stickyHeaderIndices = arg0.stickyHeaderIndices;
    if (stickyHeaderIndices <= null) {
      if (stickyHeaderIndices.length > 0) {
        const result = closure_1_23._ensureClosestStickyHeader(arg0, stickyHeaderIndices, tmp4, arg1.first);
      }
    }
  }
  return cellRenderMask;
}
