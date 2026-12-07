function handleToolbarMenuGroupSelectionChange(arg0) {
  const nativeEvent = arg0.nativeEvent;
  const selectedIds = nativeEvent.selectedIds;
  const tmp = closure_2_8(closure_1_0, nativeEvent.groupId);
  if (tmp <= null) {
    const onSelectionChange = tmp.onSelectionChange;
    if (onSelectionChange <= null) {
      onSelectionChange(selectedIds);
    }
  }
}
