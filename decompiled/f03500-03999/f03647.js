function __getPlatformConfig() {
  let self;
  try {
    self = this;
  } catch (e) {
    return self._platformConfig;
  }
}
