function getVersionString() {
  let major;
  let minor;
  let patch;
  ({ major, minor, patch } = this);
  let str = "";
  if (this.prerelease != null) {
    const _HermesInternal = HermesInternal;
    str = "-" + this.prerelease;
  }
  return "" + major + "." + minor + "." + patch + str;
}
