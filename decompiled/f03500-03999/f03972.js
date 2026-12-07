function _resetData() {
  const self = this;
  this._anyBlankStartTime = null;
  if (typeof closure_1_1 !== "function") {
    const merged = Object.assign();
  }
  self._info = Object.assign({ any_blank_count: 0, any_blank_ms: 0, any_blank_speed_sum: 0, mostly_blank_count: 0, mostly_blank_ms: 0, pixels_blank: 0, pixels_sampled: 0, pixels_scrolled: 0, total_time_spent: 0, sample_count: 0 });
  self._mostlyBlankStartTime = null;
  self._samplesStartTime = null;
}
