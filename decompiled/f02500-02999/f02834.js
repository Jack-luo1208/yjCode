function sort() {
  const _searchParams = this._searchParams;
  const items = [];
  HermesBuiltin.applyArguments(_searchParams.entries(), 0);
  this._searchParams = new Map(items.sort(() => { /* body not rendered: F7973 */ }));
  const map = new Map(items.sort(() => { /* body not rendered: F7973 */ }));
}
