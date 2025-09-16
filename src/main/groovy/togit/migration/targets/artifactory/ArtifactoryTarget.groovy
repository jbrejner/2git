package togit.migration.targets.artifactory

import org.jfrog.artifactory.client.*

import org.slf4j.LoggerFactory
import togit.migration.targets.MigrationTarget
import togit.migration.targets.artifactory.actions.Publish

class ArtifactoryTarget implements MigrationTarget {

    final static LOG = LoggerFactory.getLogger(this.class)

    Artifactory client
    ArtifactoryOptions options

    @Override
    void prepare() {
    }

    @Override
    void cleanup() {
        client.close()
    }

    /**
     * Publish given file to this Artifactory
     * @param path The artifact path to publish to
     * @param file The file to publish
     */
    void publish(String path, File file) {
        addAction('publish', new Publish(getClient(), options.repository, path, file))
    }

    Artifactory getClient() {
        client = client ?: ArtifactoryClientBuilder.create().setUrl(options.url).setUser(options.user).setPassword(options.password).build()
        client
    }
}
