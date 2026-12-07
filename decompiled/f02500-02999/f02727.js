function append(arg0, arg1) {
  const _parts = this._parts;
  const items = [, ];
  items[0] = arg0;
  items[1] = arg1;
  _parts.push(items);
}
