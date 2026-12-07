function FillRateHelper(arg0) {
  const prototype = new.target.prototype;
  if (typeof closure_1_1 !== "function") {
    const merged = Object.assign();
  }
  const merged1 = Object.assign({ _anyBlankStartTime: null, _enabled: false, _info: null, _mostlyBlankStartTime: null, _samplesStartTime: null });
  merged1[2] = Object.assign({ any_blank_count: 0, any_blank_ms: 0, any_blank_speed_sum: 0, mostly_blank_count: 0, mostly_blank_ms: 0, pixels_blank: 0, pixels_sampled: 0, pixels_scrolled: 0, total_time_spent: 0, sample_count: 0 });
  merged1._listMetrics = arg0;
  const tmp2 = closure_1_4 || 0;
  merged1._enabled = tmp2 > Math.random();
  merged1._resetData();
  return merged1;
}
