resolvers += MavenRepository("HMRC-open-artefacts-maven2", "https://open.artefacts.tax.service.gov.uk/maven2")
resolvers += Resolver.url("HMRC-open-artefacts-ivy2", url("https://open.artefacts.tax.service.gov.uk/ivy2"))(Resolver.ivyStylePatterns)

addSbtPlugin("com.github.sbt"    % "sbt-header"         % "5.11.0")
addSbtPlugin("uk.gov.hmrc"       % "sbt-settings"       % "5.0.0")
addSbtPlugin("uk.gov.hmrc"       % "sbt-setting-keys"   % "1.0.0")
addSbtPlugin("uk.gov.hmrc"       % "sbt-git-versioning" % "2.8.0")
