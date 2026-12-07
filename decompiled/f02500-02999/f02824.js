function append(arg0, arg1) {
  let _searchParams;
  let _searchParams2;
  ({ _searchParams, _searchParams: _searchParams2 } = this);
  if (_searchParams.has(arg0)) {
    const value = _searchParams2.get(arg0);
    if (value <= null) {
      value.push(arg1);
    }
  } else {
    const items = [];
    items[0] = arg1;
    const result = _searchParams2.set(arg0, items);
  }
}
