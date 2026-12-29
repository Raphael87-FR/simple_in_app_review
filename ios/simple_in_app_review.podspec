Pod::Spec.new do |s|
  s.name             = 'simple_in_app_review'
  s.version          = '0.1.0'
  s.summary          = 'Ask the App Store to show its review prompt from a Flutter app.'
  s.homepage         = 'https://github.com/Raphael87-FR/simple_in_app_review'
  s.license          = { :type => 'BSD-3-Clause', :file => '../LICENSE' }
  s.author           = 'Raphaël Gauthier'
  s.source           = { :path => '.' }
  s.source_files     = 'simple_in_app_review/Sources/simple_in_app_review/**/*.swift'
  s.dependency 'Flutter'
  s.platform         = :ios, '15.0'
  s.swift_version    = '5.0'

  # Flutter.framework does not contain a i386 slice.
  s.pod_target_xcconfig = { 'DEFINES_MODULE' => 'YES', 'EXCLUDED_ARCHS[sdk=iphonesimulator*]' => 'i386' }
end
