function _getCellKey() {
  const context = this.context;
  let str;
  if (context != null) {
    str = context.cellKey;
  }
  if (!str) {
    str = "rootList";
  }
  return str;
}
