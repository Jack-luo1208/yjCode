function isLoadedFromServer() {
  const self = this;
  let tmp = this.serverUrl != null;
  if (tmp) {
    tmp = self.serverUrl !== "";
  }
  if (tmp) {
    tmp = !(self.asset.type === "xml" && true);
    const tmp2 = self.asset.type === "xml" && true;
  }
  return tmp;
}
